import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;

public class Server {
    public static void main(String[] args) throws IOException {
        GreetingService service = new GreetingService();

        CounterService counterService = new CounterService();

        GreetingHandler greetingHandler = new GreetingHandler(service);

        TimeHandler timeHandler = new TimeHandler();

        CounterHandler counterHandler = new CounterHandler(counterService);

        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 8080), 0);

        server.createContext("/greeting", greetingHandler);

        server.createContext("/time", timeHandler);

        server.createContext("/counter", counterHandler);

        server.start();

        System.out.println("http://127.0.0.1:8080");
    }

}