package myHttpServer;

import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Serv {
    public static void main() throws IOException {
        try (ServerSocket serverSocket = new ServerSocket(8080, 50, InetAddress.getLoopbackAddress())) {
            System.out.println("http://localhost:8080");

            while (true) {

                try (Socket socket = serverSocket.accept()) {

                    socket.setSoTimeout(5000);

                    HttpRequest.handleRequest(socket);
                }
            }

        }
    }
}
