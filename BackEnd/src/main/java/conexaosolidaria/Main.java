package conexaosolidaria;

import conexaosolidaria.config.ApplicationConfig;
import conexaosolidaria.server.ApplicationServer;

public class Main {
    public static void main(String[] args) {
        if (Boolean.parseBoolean(System.getenv("RENDER"))) {
            requireConfigured("CORS_ALLOWED_ORIGINS");
            if (isBlank(System.getenv("DATABASE_URL")) && isBlank(System.getenv("DB_URL"))
                    && isBlank(System.getenv("PGHOST"))) {
                throw new IllegalStateException("Configure DATABASE_URL, DB_URL ou as variaveis PGHOST/PGDATABASE/PGUSER/PGPASSWORD no Render.");
            }
        }
        String jwtSecret = System.getenv("JWT_SECRET");
        if (Boolean.parseBoolean(System.getenv("RENDER")) && (jwtSecret == null || jwtSecret.length() < 32)) {
            throw new IllegalStateException("Configure JWT_SECRET (minimo 32 caracteres) no ambiente do Render.");
        }
        int port;
        try {
            port = Integer.parseInt(System.getenv().getOrDefault("PORT", "8080"));
            if (port < 1 || port > 65535) throw new NumberFormatException("fora do intervalo");
        } catch (NumberFormatException e) {
            throw new IllegalStateException("A variavel PORT deve conter uma porta entre 1 e 65535.", e);
        }
        ApplicationConfig config = new ApplicationConfig();
        ApplicationServer server = config.createServer(port);

        server.start();
        System.out.println("Backend Conexao Solidaria iniciado na porta " + port);
    }

    private static void requireConfigured(String name) {
        if (isBlank(System.getenv(name))) {
            throw new IllegalStateException("Configure " + name + " no ambiente do Render com as origens HTTPS do frontend.");
        }
    }

    private static boolean isBlank(String value) {
        return value == null || value.isBlank();
    }
}
