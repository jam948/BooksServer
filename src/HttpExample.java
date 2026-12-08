import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class HttpExample {
    public static void main() throws IOException, InterruptedException {
        HttpClient client = HttpClient.newHttpClient();

        String json = """
        {
            "name": "Alex",
            "age": 25
        }
        """;

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("https://httpbin.org/get"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        System.out.println("Status " + response.statusCode());
        System.out.println("Headers " + response.headers());
        System.out.println("Body " + response.body());
    }
}
