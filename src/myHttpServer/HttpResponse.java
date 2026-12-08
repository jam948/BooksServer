package myHttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class HttpResponse {
    public static void sendResponse(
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
