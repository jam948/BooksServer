import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Server {
    static void main() throws IOException {
        CalculatorService service = new CalculatorService();

        CalculatorHandler handler = new CalculatorHandler(service);

        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 8080), 0);

        server.createContext("/calculator", handler);

        server.start();

        System.out.println("http://127.0.0.1:8080");
    }

}
