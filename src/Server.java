import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.Objects;

public class Server {
    public static void main() throws IOException {
        try(ServerSocket serverSocket = new ServerSocket(8080)) {
            System.out.println("Сервер запущен!");

            try (Socket socket = serverSocket.accept();

                 BufferedReader reader = new BufferedReader(
                         new InputStreamReader(
                                 socket.getInputStream(),
                                 StandardCharsets.UTF_8
                         )
                 );

                 PrintWriter writer = new PrintWriter(
                         socket.getOutputStream(),
                         true,
                         StandardCharsets.UTF_8
                 )
            )  {
                String name;
                do {
                    writer.println("Введите ваше имя: ");

                    name = reader.readLine();

                    writer.println("Привет, " + name + "!");
                }
                while (!Objects.equals(name, "exit"));

            }
        }
    }
}
