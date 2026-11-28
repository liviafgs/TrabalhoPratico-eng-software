package conexaosolidaria.security;

import conexaosolidaria.model.PerfilUsuario;
import conexaosolidaria.model.Usuario;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class TokenServiceTest {
    @Test
    void createsStatelessSignedJwtAndRejectsTampering() {
        byte[] secret = "unit-test-signing-secret-at-least-32-bytes".getBytes(java.nio.charset.StandardCharsets.UTF_8);
        TokenService issuer = new TokenService(secret);
        TokenService verifier = new TokenService(secret);
        Usuario user = new Usuario(41, "Ana Silva", "ana@example.org", "hash",
                PerfilUsuario.INSTITUICAO_BENEFICIARIA, LocalDateTime.now());
        String token = issuer.createToken(user);

        assertEquals(3, token.split("\\.").length);
        assertEquals("Ana Silva", verifier.findUserByToken(token).orElseThrow().nome());
        assertEquals(PerfilUsuario.INSTITUICAO_BENEFICIARIA,
                verifier.findUserByToken(token).orElseThrow().perfil());
        assertTrue(verifier.findUserByToken(token + "x").isEmpty());
    }
}
