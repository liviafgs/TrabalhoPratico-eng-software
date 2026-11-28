package conexaosolidaria.security;

import conexaosolidaria.dto.AuthenticatedUser;
import conexaosolidaria.model.Usuario;
import conexaosolidaria.model.PerfilUsuario;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.time.Instant;
import java.util.Base64;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Small HS256 JWT implementation using only the JDK. */
public class TokenService {
    private static final long TOKEN_TTL_SECONDS = 7 * 24 * 60 * 60;
    private static final Base64.Encoder ENCODER = Base64.getUrlEncoder().withoutPadding();
    private static final Base64.Decoder DECODER = Base64.getUrlDecoder();
    private final byte[] secret;

    public TokenService() {
        String configuredSecret = System.getenv("JWT_SECRET");
        if (configuredSecret == null || configuredSecret.isBlank()) {
            secret = new byte[32];
            new SecureRandom().nextBytes(secret); // local development only; Render must configure JWT_SECRET.
        } else {
            secret = validateSecret(configuredSecret.getBytes(StandardCharsets.UTF_8));
        }
    }

    TokenService(byte[] secret) {
        this.secret = validateSecret(secret.clone());
    }

    private static byte[] validateSecret(byte[] value) {
        if (value.length < 32) throw new IllegalStateException("JWT_SECRET deve ter ao menos 32 bytes.");
        return value;
    }

    public String createToken(Usuario usuario) {
        long now = Instant.now().getEpochSecond();
        String name = ENCODER.encodeToString(usuario.getNome().getBytes(StandardCharsets.UTF_8));
        String email = ENCODER.encodeToString(usuario.getEmail().getBytes(StandardCharsets.UTF_8));
        String payload = "{\"sub\":\"" + usuario.getId() + "\",\"iat\":" + now + ",\"exp\":"
                + (now + TOKEN_TTL_SECONDS) + ",\"name_b64\":\"" + name + "\",\"email_b64\":\"" + email
                + "\",\"perfil\":\"" + usuario.getPerfil().name() + "\"}";
        String unsigned = ENCODER.encodeToString("{\"alg\":\"HS256\",\"typ\":\"JWT\"}".getBytes(StandardCharsets.UTF_8))
                + "." + ENCODER.encodeToString(payload.getBytes(StandardCharsets.UTF_8));
        return unsigned + "." + ENCODER.encodeToString(sign(unsigned));
    }

    public Optional<AuthenticatedUser> findUserByToken(String token) {
        if (token == null) return Optional.empty();
        try {
            String[] parts = token.trim().split("\\.");
            if (parts.length != 3) return Optional.empty();
            String unsigned = parts[0] + "." + parts[1];
            if (!MessageDigest.isEqual(sign(unsigned), DECODER.decode(parts[2]))) return Optional.empty();
            String header = new String(DECODER.decode(parts[0]), StandardCharsets.UTF_8);
            if (!header.equals("{\"alg\":\"HS256\",\"typ\":\"JWT\"}")) return Optional.empty();
            String payload = new String(DECODER.decode(parts[1]), StandardCharsets.UTF_8);
            long id = longClaim(payload, "sub");
            long expires = longClaim(payload, "exp");
            if (id <= 0 || expires <= Instant.now().getEpochSecond()) return Optional.empty();
            String name = decodedStringClaim(payload, "name_b64");
            String email = decodedStringClaim(payload, "email_b64");
            PerfilUsuario perfil = PerfilUsuario.valueOf(stringClaim(payload, "perfil"));
            return Optional.of(new AuthenticatedUser(id, name, email, perfil));
        } catch (RuntimeException e) {
            return Optional.empty();
        }
    }

    private byte[] sign(String value) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(secret, "HmacSHA256"));
            return mac.doFinal(value.getBytes(StandardCharsets.US_ASCII));
        } catch (Exception e) {
            throw new IllegalStateException("Nao foi possivel assinar o token de autenticacao.", e);
        }
    }

    private static long longClaim(String json, String claim) {
        Matcher matcher = Pattern.compile("\\\"" + claim + "\\\"\\s*:\\s*\\\"?(\\d+)\\\"?").matcher(json);
        if (!matcher.find()) throw new IllegalArgumentException("Claim ausente.");
        return Long.parseLong(matcher.group(1));
    }

    private static String stringClaim(String json, String claim) {
        Matcher matcher = Pattern.compile("\\\"" + claim + "\\\"\\s*:\\s*\\\"([^\\\"]*)\\\"").matcher(json);
        if (!matcher.find()) throw new IllegalArgumentException("Claim ausente.");
        return matcher.group(1);
    }

    private static String decodedStringClaim(String json, String claim) {
        return new String(DECODER.decode(stringClaim(json, claim)), StandardCharsets.UTF_8);
    }
}
