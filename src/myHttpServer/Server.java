package myHttpServer;


import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

public class Server {

    public static void main(String[] args) throws IOException {

        try (ServerSocket serverSocket = new ServerSocket(
                8080, 50, InetAddress.getLoopbackAddress())) {

            System.out.println("http://localhost:8080");

            while (true) {

                try (Socket socket = serverSocket.accept()) {

                    socket.setSoTimeout(5000);

                    handleRequest(socket);

                } catch (IOException e) {

                    System.out.println(
                            "Ошибка соединения: " + e.getMessage()
                    );
                }
            }
        }
    }

    private static void handleRequest(Socket socket)
            throws IOException {

        BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        socket.getInputStream(),
                        StandardCharsets.UTF_8
                )
        );

        String requestLine = reader.readLine();

        if (requestLine == null || requestLine.isEmpty()) {
            return;
        }

        // Читаем остальные заголовки
        String line;

        while ((line = reader.readLine()) != null
                && !line.isEmpty()) {
            // Пока заголовки нам не нужны
        }

        String[] parts = requestLine.split(" ");

        if (parts.length != 3) {
            sendResponse(
                    socket, "400 Bad Request",
                    "text/plain", "Invalid request"
            );
            return;
        }

        String method = parts[0];
        String path = parts[1].split("\\?", 2)[0];

        System.out.println(method + " " + path);

        if (!method.equals("GET")) {
            sendResponse(
                    socket, "405 Method Not Allowed",
                    "text/plain", "Only GET is supported"
            );
            return;
        }

        switch (path) {

            case "/" -> sendResponse(
                    socket,
                    "200 OK",
                    "text/html",
                    "<h1>My first HTTP server!</h1>"
            );

            case "/hello" -> sendResponse(
                    socket,
                    "200 OK",
                    "text/plain",
                    "Hello, World!"
            );

            case "/users" -> sendResponse(
                    socket,
                    "200 OK",
                    "application/json",
                    """
                    [
                        {"id": 1, "name": "Alex"},
                        {"id": 2, "name": "Max"}
                    ]
                    """
            );

            default -> sendResponse(
                    socket,
                    "404 Not Found",
                    "text/plain",
                    "Resource not found"
            );
        }
    }

    private static void sendResponse(
            Socket socket,
            String status,
            String contentType,
            String body
    ) throws IOException {

        byte[] bodyBytes =
                body.getBytes(StandardCharsets.UTF_8);

        String headers =
                "HTTP/1.1 " + status + "\r\n" +
                        "Content-Type: " + contentType +
                        "; charset=UTF-8\r\n" +
                        "Content-Length: " + bodyBytes.length + "\r\n" +
                        "Connection: close\r\n";

        if (status.startsWith("405")) {
            headers += "Allow: GET\r\n";
        }

        headers += "\r\n";

        OutputStream output = socket.getOutputStream();

        output.write(
                headers.getBytes(StandardCharsets.UTF_8)
        );

        output.write(bodyBytes);
        output.flush();
    }
}

