import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

public class CounterHandler implements HttpHandler {
    private final CounterService service;

    public CounterHandler(CounterService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try (exchange) {
            String[] parts = exchange.getRequestURI().getRawPath().split("/");

            if (parts.length == 2) {
                int result = service.getCounter();

                GreetingHandler.send(exchange, 200, "text/plain; charset=UTF-8", String.valueOf(result));
            }
            else if (parts.length == 3) {
                String query = parts[2];
                System.out.println(query);
                if (query.equals("increment")) {
                    service.increment();
                } else {
                    service.reset();
                }
            }
        }
    }
}
