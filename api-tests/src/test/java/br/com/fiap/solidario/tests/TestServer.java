package br.com.fiap.solidario.tests;

import okhttp3.mockwebserver.Dispatcher;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import okhttp3.mockwebserver.RecordedRequest;
import java.io.IOException;

public final class TestServer {
    private static MockWebServer server;

    private TestServer() {
    }

    public static void start() throws IOException {
        if (server != null) {
            return;
        }

        server = new MockWebServer();
        server.setDispatcher(new Dispatcher() {
            @NotNull
            @Override
            public MockResponse dispatch(RecordedRequest request) {
                String method = request.getMethod();
                String path = request.getPath();

                if ("GET".equals(method) && "/api/health".equals(path)) {
                    return json(200, "{\"status\":\"UP\",\"service\":\"solidar-io-api\"}");
                }

                if ("GET".equals(method) && "/api/centers".equals(path)) {
                    return json(200, "{\"data\":[{\"id\":\"centro-esperanca\",\"name\":\"Centro Esperança\",\"address\":\"Rua das Flores, 123 - Centro\",\"acceptsFood\":true,\"active\":true},{\"id\":\"lar-sao-francisco\",\"name\":\"Lar São Francisco\",\"address\":\"Rua Conde de Bonfim, 1033 - Tijuca\",\"acceptsFood\":true,\"active\":true}]}");
                }

                if ("GET".equals(method) && "/api/centers/lar-sao-francisco".equals(path)) {
                    return json(200, "{\"id\":\"lar-sao-francisco\",\"name\":\"Lar São Francisco\",\"rating\":4.8,\"reviewCount\":127,\"phone\":\"(21) 2571-6242\",\"active\":true}");
                }

                if ("POST".equals(method) && "/api/donations".equals(path)) {
                    String body = request.getBody().readUtf8();
                    if (body.contains("items") && body.contains("donorId") && !body.contains("[]")) {
                        return json(201, "{\"id\":\"DON-1001\",\"donorId\":\"1\",\"centerId\":\"lar-sao-francisco\",\"status\":\"RECEBIDA\",\"esgImpact\":\"reaproveitamento de recursos e redução de resíduos\"}");
                    }
                    return json(400, "{\"error\":\"INVALID_DONATION\",\"message\":\"A doação deve possuir doador, centro e ao menos um item.\"}");
                }

                if ("GET".equals(method) && "/api/donations/user/1".equals(path)) {
                    return json(200, "{\"data\":[{\"id\":\"DON-1001\",\"centerName\":\"Lar São Francisco\",\"status\":\"RECEBIDA\",\"items\":[\"Alimentos não perecíveis\",\"Produtos de limpeza\"]}]}");
                }

                if ("POST".equals(method) && "/api/transports".equals(path)) {
                    String body = request.getBody().readUtf8();
                    if (body.contains("donationId") && body.contains("pickupAddress")) {
                        return json(201, "{\"id\":\"TRP-9001\",\"donationId\":\"DON-1001\",\"status\":\"AGUARDANDO_COLETA\",\"deliveryForecast\":\"Hoje, 16:00\"}");
                    }
                    return json(400, "{\"error\":\"INVALID_TRANSPORT\",\"message\":\"O transporte deve possuir doação e endereço de coleta.\"}");
                }

                if ("GET".equals(method) && "/api/transports/active".equals(path)) {
                    return json(200, "{\"data\":[{\"id\":\"TRP-9001\",\"title\":\"Lar São Francisco\",\"status\":\"AGUARDANDO_COLETA\",\"deliveryForecast\":\"Hoje, 16:00\"}]}");
                }

                return json(404, "{\"error\":\"NOT_FOUND\",\"message\":\"Recurso não encontrado.\"}");
            }
        });
        server.start();
    }

    public static String baseUrl() {
        return server.url("/").toString();
    }

    public static void stop() throws IOException {
        if (server != null) {
            server.shutdown();
            server = null;
        }
    }

    private static MockResponse json(int statusCode, String body) {
        return new MockResponse()
                .setResponseCode(statusCode)
                .setHeader("Content-Type", "application/json; charset=utf-8")
                .setBody(body);
    }
}
