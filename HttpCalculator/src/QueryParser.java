import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;

public class QueryParser {
    public static Map<String, String> parse(String query) {
        Map<String, String> params = new HashMap<>();

        if (query.isEmpty()) {
            return params;
        }

        for (String pair : query.split("&")) {
            String[] parts = pair.split("=", 2);

            String key = URLDecoder.decode(
                    parts[0], StandardCharsets.UTF_8
            );

            String value = URLDecoder.decode(
                    parts.length == 2 ? parts[1] : "",
                    StandardCharsets.UTF_8
            );

            params.put(key, value);
        }
        return params;
    }

}
