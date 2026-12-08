import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class Main {
    static void main() {
        String title = URLDecoder.decode(
                "Effective%20Java",
                StandardCharsets.UTF_8
        );

        System.out.println(title);
    }

    private static Map<String, String> parseQuery(String query) {
        query = URLDecoder.decode(query, StandardCharsets.UTF_8);

        Map<String, String> params = new HashMap<>();

        if(query == null || query.isEmpty()) {
            return params;
        }

        String[] pairs = query.split("&");

        for (String pair : pairs) {
            String[] parts = pair.split("=", 2);

            String key = parts[0];
            String value = parts.length == 2 ? parts[1] : "";

            params.put(key, value);
        }
        return params;
    }


}
