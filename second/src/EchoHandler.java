import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class EchoHandler implements HttpHandler {
    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try (exchange) {
            if (!exchange.getRequestMethod().equals("POST")) {
                exchange.getResponseHeaders()
                        .set("Allow", "POST");

                exchange.sendResponseHeaders(405, -1);

                return;
            }

            byte[] requestBytes = exchange.getRequestBody().readNBytes(65537);

            if (requestBytes.length > 65536) {
                exchange.sendResponseHeaders(413, -1);
                return;
            }

            String body = new String(
                    requestBytes,
                    StandardCharsets.UTF_8
            );
            System.out.println("Получено: " + body);

            exchange.getResponseHeaders().set(
                    "Content-Type",
                    "text/plain; charset=UTF-8"
            );

            exchange.sendResponseHeaders(
                    200, requestBytes.length
            );

            exchange.getResponseBody().write(requestBytes);
        }
    }
}
