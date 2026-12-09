import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.time.LocalDateTime;

public class TimeHandler implements HttpHandler {
    private final LocalDateTime now;

    public TimeHandler() {
        now = LocalDateTime.now();
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try (exchange) {
            GreetingHandler.send(exchange, 200, "text/plain; charset=UTF-8", String.valueOf(now));
        }
    }
}
