import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class InspectHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        String method = exchange.getRequestMethod();

        String path = exchange.getRequestURI().getPath();

        String query = exchange.getRequestURI().getRawQuery();

        String userAgent = exchange.getRequestHeaders().getFirst("User-Agent");

        String response = """
                Method: %s
                Path: %s
                Query: %s
                User-Agent: %s
                """.formatted(method, path, query, userAgent);

        byte[] bytes = response.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set(
                "Content-Type",
                "text/plain; charset=UTF-8"
        );

        exchange.sendResponseHeaders(200, bytes.length);

        try(var output = exchange.getResponseBody()) {
            output.write(bytes);
        }
    }
}
