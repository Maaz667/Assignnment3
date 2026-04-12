package sheridan.mahmomaa.assignment3.data;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;
import sheridan.mahmomaa.assignment3.model.Book;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

@Component
public class BookDataLoader {

    private final List<Book> books = new ArrayList<>();

    @PostConstruct
    public void loadData() {
        try {
            ObjectMapper mapper = new ObjectMapper();
            InputStream input = getClass().getResourceAsStream("/books.json");
            JsonNode root = mapper.readTree(input).get("books");

            for (JsonNode node : root) {
                Book book = mapper.treeToValue(node, Book.class);
                books.add(book);
            }

        } catch (Exception e) {
            throw new RuntimeException("Failed to load books.json", e);
        }
    }

    // -------------------- GET ALL --------------------
    public List<Book> getBooks() {
        return books;
    }

    // -------------------- GET BY ID --------------------
    public Book getBookById(String id) {
        return books.stream()
                .filter(b -> b.getItemId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    // -------------------- CREATE --------------------
    public void addBook(Book book) {
        books.add(book);
    }

    // -------------------- UPDATE --------------------
    public void updateBook(String id, Book updated) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).getItemId().equalsIgnoreCase(id)) {
                books.set(i, updated);
                return;
            }
        }
    }

    // -------------------- DELETE --------------------
    public void deleteBook(String id) {
        books.removeIf(b -> b.getItemId().equalsIgnoreCase(id));
    }
}

