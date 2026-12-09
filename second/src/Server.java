import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Server {
    static void main() throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", 8080), 0);

        server.createContext("/hello", new HelloHandler());

        server.createContext("/inspect", new InspectHandler());
        server.createContext("/echo", new EchoHandler());

        server.start();

        System.out.println("Server start!");

    }

}