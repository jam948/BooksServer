import com.sun.net.httpserver.HttpExchange;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class ResponseUtils {
    public static void send(
            HttpExchange exchange,
            int status,
            String contentType,
            String body
    ) throws IOException {
        byte[] bytes = body.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders()
                .set("Content-Type", contentType);

        exchange.sendResponseHeaders(status, bytes.length == 0 ? -1 : bytes.length);

        try (var output = exchange.getResponseBody())  {
            output.write(bytes);
        }
    }

    public static void text(
            HttpExchange exchange,
            int status,
            String body
    ) throws IOException {
        send(exchange, status, "text/plain; charset=UTF-8", body);
    }
}
