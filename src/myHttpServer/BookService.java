package myHttpServer;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookService {
    private final List<Book> bookList = List.of(new Book(1, "first", "daniil"), new Book(2, "second", "daniil"));

    public Optional<Book> findBook(int id) {
        return bookList.stream()
                .filter(book -> book.id() == id)
                .findFirst();
    }

    public List<Book> getAllBooks() {
        return bookList;
    }


}
