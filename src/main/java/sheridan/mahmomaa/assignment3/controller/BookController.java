package sheridan.mahmomaa.assignment3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import sheridan.mahmomaa.assignment3.data.BookDataLoader;
import sheridan.mahmomaa.assignment3.exception.BookNotFoundException;
import sheridan.mahmomaa.assignment3.model.Book;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books API", description = "Endpoints for accessing book data")
public class BookController {

    private final BookDataLoader loader;

    public BookController(BookDataLoader loader) {
        this.loader = loader;
    }

    @GetMapping
    @Operation(summary = "Get all books")
    public List<Book> getAllBooks() {
        return loader.getBooks();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get a book by ID")
    public Book getBookById(@PathVariable String id) {
        Book book = loader.getBookById(id);
        if (book == null) {
            throw new BookNotFoundException(id);
        }
        return book;
    }
}
