import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class GreetingHandler implements HttpHandler {
    private final GreetingService service;

    public GreetingHandler(GreetingService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try (exchange) {


            String name = parse(exchange.getRequestURI().getRawQuery()).get("name");

            String result = service.greeting(name);

            send(exchange, 200, "text/plain; charset=UTF-8", String.valueOf(result));
        }
    }


    private static Map<String, String> parse(String query) {
        Map<String, String> params = new HashMap<>();

        if (query.isEmpty()) {
            return params;
        }

        String[] parts = query.split("=", 2);

        String key = URLDecoder.decode(parts[0], StandardCharsets.UTF_8);

        String value = URLDecoder.decode(parts.length == 2 ? parts[1] : "", StandardCharsets.UTF_8);

        params.put(key, value);

        return params;
    }

    public static void send(HttpExchange exchange, int status, String contentType, String body) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set("Content-Type", contentType);

        exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);

        try (var output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }
}
