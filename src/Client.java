import javax.imageio.IIOException;
import java.io.*;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Client {
    static void main() throws IOException {
        try (Socket socket = new Socket("localhost", 8080);

             BufferedReader reader = new BufferedReader(
                     new InputStreamReader(
                             socket.getInputStream(),
                             StandardCharsets.UTF_8
             ));

             PrintWriter writer = new PrintWriter(
                     socket.getOutputStream(),
                     true,
                     StandardCharsets.UTF_8);
        ) {
            while (true) {
                String response = reader.readLine();
                System.out.println(response);

                Scanner scanner = new Scanner(System.in);

                writer.println(scanner.nextLine());

                response = reader.readLine();

                System.out.println(response);
            }

        }

    }
}
