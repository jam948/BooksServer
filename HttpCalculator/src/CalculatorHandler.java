import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpHandler;

import java.io.IOException;
import java.util.Map;
import java.util.Set;

public class CalculatorHandler implements HttpHandler {
    private final CalculatorService service;

    public CalculatorHandler(CalculatorService service) {
        this.service = service;
    }

    @Override
    public void handle(HttpExchange exchange) throws IOException {
        try (exchange) {
            String path = exchange.getRequestURI().getPath();
            if (!Set.of(
                    "/calculator/add",
                    "/calculator/subtract",
                    "/calculator/multiply",
                    "/calculator/divide"
            ).contains(path)) {

                ResponseUtils.text(
                        exchange, 404, "Not found"
                );

                return;
            }

            if (!exchange.getRequestMethod().equals("GET")) {
                exchange.getResponseHeaders()
                        .set("Allow", "GET");

                ResponseUtils.text(
                        exchange, 405, "Method not allowed"
                );

                return;
            }

            String operation = path.substring("/calculator/".length());

            try {
                Map<String, String> params = QueryParser.parse(exchange.getRequestURI().getRawQuery());

                int a = Integer.parseInt(params.get("a"));

                int b = Integer.parseInt(params.get("b"));

                int result = service.calculate(operation, a, b);

                ResponseUtils.text(
                        exchange,
                        200,
                        String.valueOf(result)
                );
            } catch (IllegalArgumentException e) {
                ResponseUtils.text(
                        exchange,
                        400,
                        "Invalid parameters or operation"
                );
            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
