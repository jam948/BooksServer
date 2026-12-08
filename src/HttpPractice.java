import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class HttpPractice {
    public static void main() throws IOException, InterruptedException {
        String json = """
        {
            "name": "Alex",
            "age": 25
        }
        """;
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите URL: ");
        String url = scanner.nextLine();
        System.out.println();

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request;
        System.out.print("Выберите метод: \n1. GET\n 2.POST");
        if (scanner.nextLine().equals("GET")) {
            request = HttpRequest.newBuilder()
                    .uri(URI.create("https://httpbin.org/get"))
                    .GET()
                    .build();
        }
        else {
            request = HttpRequest.newBuilder()
                    .uri(URI.create("https://httpbin.org/get"))
                    .header("Content-Type", "application/json")
                    .POST(HttpRequest.BodyPublishers.ofString(json))
                    .build();
        }

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Status " + response.statusCode());
        System.out.println("Headers " + response.headers());
        System.out.println("Body " + response.body());
    }

}
