package myHttpServer;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;

public class HttpRequest {
    private static final BookService bookService = new BookService();

    public static void handleRequest(Socket socket) throws IOException {
        try(BufferedReader reader = new BufferedReader(
                new InputStreamReader(
                        socket.getInputStream(),
                        StandardCharsets.UTF_8)
        )) {
            String requestLine = reader.readLine();

            if (requestLine == null || requestLine.isEmpty()) {
                return;
            }

            String line;

            while ((line = reader.readLine()) != null
                    && !line.isEmpty()) {}

            String[] parts = requestLine.split(" ");

            if (parts.length != 3) {
                HttpResponse.sendResponse(
                        socket, "400 Bad Request",
                        "text/plain", "Invalid request"
                );
                return;
            }

            String method = parts[0];
            String path = parts[1].split("\\?", 2)[0];

            System.out.println(method + " " + path);

            if (!method.equals("GET")) {
                HttpResponse.sendResponse(
                        socket, "405 Method Not Allowed",
                        "text/plain", "Only GET is supported"
                );
                return;
            }

            switch (path) {
                case "/books":
                case "/book":
                    String allBooksJson = getAllBooksJson(bookService.getAllBooks());
                    HttpResponse.sendResponse(socket, "200 OK", "application/json", allBooksJson);
                    break;

                default:
                    if(path.startsWith("/books/")) {
                        handleGetBookById(socket, path);
                    } else {
                        HttpResponse.sendResponse(socket, "404 Not Found", "text/plain", "Not Found");
                    }
                    break;
            }
        } finally {
            socket.close();
        }
    }

    private static void handleGetBookById(Socket socket, String path) throws IOException {
        String idStr = path.substring("/books/".length());

        try {
            int id = Integer.parseInt(idStr);
            Optional<Book> bookOpt = bookService.findBook(id);

            if (bookOpt.isPresent()) {
                String json = bookToJson(bookOpt.get());
                HttpResponse.sendResponse(socket, "200 OK", "application/json", json);
            } else {
                String errorJson = "{\"error\": \"Book with id " + id + " not found\"}";
                HttpResponse.sendResponse(socket, "404 Not Found", "application/json", errorJson);
            }
        } catch (NumberFormatException e) {
            HttpResponse.sendResponse(socket, "400 Bad Request", "application/json", "{\"error\": \"Invalid ID format\"}");
        }
    }

    private static String getAllBooksJson(List<Book> books) {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < books.size(); i++) {
            sb.append(bookToJson(books.get(i)));
            if (i < books.size() - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    private static String bookToJson(Book book) {
        return String.format(
                "{\"id\": %d, \"title\": \"%s\", \"author\": \"%s\"}",
                book.id(), book.title(), book.author()
        );
    }
}
