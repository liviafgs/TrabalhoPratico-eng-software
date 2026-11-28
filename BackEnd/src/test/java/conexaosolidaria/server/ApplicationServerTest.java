package conexaosolidaria.server;

import org.junit.jupiter.api.Test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

import static org.junit.jupiter.api.Assertions.*;

class ApplicationServerTest {
    private final HttpClient client = HttpClient.newHttpClient();

    @Test
    void healthEndpointRespondsWithoutDatabaseAndIncludesCorsForAllowedOrigin() throws Exception {
        int port = freePort();
        try (ApplicationServer server = new ApplicationServer(port,
                "https://conexao.vercel.app,https://www.conexaosolidaria.org")) {
            server.start();
            HttpResponse<String> response = client.send(HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/health"))
                    .header("Origin", "https://conexao.vercel.app").GET().build(), HttpResponse.BodyHandlers.ofString());
            assertEquals(200, response.statusCode());
            assertEquals("{\"status\":\"ok\"}", response.body());
            assertEquals("https://conexao.vercel.app", response.headers().firstValue("Access-Control-Allow-Origin").orElseThrow());

            HttpResponse<String> customDomain = client.send(HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/health"))
                    .header("Origin", "https://www.conexaosolidaria.org").GET().build(), HttpResponse.BodyHandlers.ofString());
            assertEquals("https://www.conexaosolidaria.org",
                    customDomain.headers().firstValue("Access-Control-Allow-Origin").orElseThrow());
        }
    }

    @Test
    void preflightHasNoBodyAndOnlyEchoesAllowedOrigin() throws Exception {
        int port = freePort();
        try (ApplicationServer server = new ApplicationServer(port,
                "https://conexao.vercel.app,https://www.conexaosolidaria.org")) {
            server.start();
            HttpRequest allowed = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/ofertas"))
                    .header("Origin", "https://conexao.vercel.app")
                    .header("Access-Control-Request-Method", "POST")
                    .header("Access-Control-Request-Headers", "authorization,content-type")
                    .method("OPTIONS", HttpRequest.BodyPublishers.noBody()).build();
            HttpResponse<String> response = client.send(allowed, HttpResponse.BodyHandlers.ofString());
            assertEquals(204, response.statusCode());
            assertEquals("", response.body());
            assertTrue(response.headers().firstValue("Access-Control-Allow-Headers").orElseThrow().contains("Authorization"));
            assertEquals("https://conexao.vercel.app", response.headers().firstValue("Access-Control-Allow-Origin").orElseThrow());

            HttpRequest denied = HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/health"))
                    .header("Origin", "https://attacker.example").method("OPTIONS", HttpRequest.BodyPublishers.noBody()).build();
            HttpResponse<String> deniedResponse = client.send(denied, HttpResponse.BodyHandlers.ofString());
            assertEquals(204, deniedResponse.statusCode());
            assertTrue(deniedResponse.headers().firstValue("Access-Control-Allow-Origin").isEmpty());
        }
    }

    @Test
    void unsupportedMethodReturnsMethodNotAllowedAndUnknownPathReturnsNotFound() throws Exception {
        int port = freePort();
        try (ApplicationServer server = new ApplicationServer(port, "")) {
            server.register("GET", "/resource", exchange -> JsonResponse.send(exchange, 200, "ok"));
            server.start();
            HttpResponse<String> wrongMethod = client.send(HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/resource"))
                    .POST(HttpRequest.BodyPublishers.noBody()).build(), HttpResponse.BodyHandlers.ofString());
            HttpResponse<String> missing = client.send(HttpRequest.newBuilder(URI.create("http://localhost:" + port + "/missing"))
                    .GET().build(), HttpResponse.BodyHandlers.ofString());
            assertEquals(405, wrongMethod.statusCode());
            assertEquals(404, missing.statusCode());
        }
    }

    private int freePort() throws Exception {
        try (java.net.ServerSocket socket = new java.net.ServerSocket(0)) {
            return socket.getLocalPort();
        }
    }
}
