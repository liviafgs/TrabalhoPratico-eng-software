package conexaosolidaria.server;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import conexaosolidaria.exception.ApiException;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.Arrays;
import java.util.stream.Collectors;

public class ApplicationServer implements AutoCloseable {
    private final int port;
    private final Set<String> allowedOrigins;
    private final Map<String, RouteHandler> routes = new LinkedHashMap<>();
    private HttpServer httpServer;

    public ApplicationServer(int port) {
        this(port, System.getenv().getOrDefault("CORS_ALLOWED_ORIGINS", "http://localhost:5500,http://127.0.0.1:5500"));
    }

    public ApplicationServer(int port, String origins) {
        this.port = port;
        this.allowedOrigins = Arrays.stream(origins.split(","))
                .map(String::trim).filter(value -> !value.isEmpty()).collect(Collectors.toUnmodifiableSet());
    }

    public void register(String method, String path, RouteHandler handler) {
        routes.put(routeKey(method, path), handler);
    }

    public void start() {
        try {
            httpServer = HttpServer.create(new InetSocketAddress(port), 0);
            httpServer.createContext("/", this::dispatch);
            httpServer.start();
        } catch (IOException e) {
            throw new IllegalStateException("Nao foi possivel iniciar o servidor.", e);
        }
    }

    @Override
    public void close() {
        if (httpServer != null) httpServer.stop(0);
    }

    private void dispatch(HttpExchange exchange) throws IOException {
        addCorsHeaders(exchange);
        if ("OPTIONS".equalsIgnoreCase(exchange.getRequestMethod())) {
            exchange.sendResponseHeaders(204, -1);
            exchange.close();
            return;
        }

        String path = exchange.getRequestURI().getPath();
        if ("GET".equalsIgnoreCase(exchange.getRequestMethod()) && ("/health".equals(path) || "/healthz".equals(path))) {
            JsonResponse.send(exchange, 200, Map.of("status", "ok"));
            return;
        }

        RouteHandler handler = routes.get(routeKey(exchange.getRequestMethod(), path));
        if (handler == null) {
            boolean pathExists = routes.keySet().stream().anyMatch(key -> key.substring(key.indexOf(' ') + 1).equals(path));
            JsonResponse.send(exchange, pathExists ? 405 : 404,
                    Map.of("erro", pathExists ? "Metodo nao permitido." : "Rota nao encontrada."));
            return;
        }

        try {
            handler.handle(exchange);
        } catch (ApiException e) {
            JsonResponse.send(exchange, e.getStatusCode(), Map.of("erro", e.getMessage()));
        } catch (IllegalArgumentException e) {
            JsonResponse.send(exchange, 400, Map.of("erro", e.getMessage()));
        } catch (Exception e) {
            System.err.println("Erro interno ao processar " + exchange.getRequestMethod() + " " + path + ": " + e.getMessage());
            e.printStackTrace(System.err);
            JsonResponse.send(exchange, 500, Map.of("erro", "Erro interno do servidor."));
        }
    }

    private void addCorsHeaders(HttpExchange exchange) {
        String origin = exchange.getRequestHeaders().getFirst("Origin");
        exchange.getResponseHeaders().set("Vary", "Origin");
        if (origin != null && allowedOrigins.contains(origin)) {
            exchange.getResponseHeaders().set("Access-Control-Allow-Origin", origin);
        }
        exchange.getResponseHeaders().set("Access-Control-Allow-Methods", "GET, POST, PUT, OPTIONS");
        exchange.getResponseHeaders().set("Access-Control-Allow-Headers", "Content-Type, Authorization, Accept");
        exchange.getResponseHeaders().set("Access-Control-Max-Age", "600");
    }

    private String routeKey(String method, String path) {
        return method.toUpperCase() + " " + path;
    }
}
