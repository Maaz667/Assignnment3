package sheridan.mahmomaa.assignment3.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;
import sheridan.mahmomaa.assignment3.data.BookDataLoader;
import sheridan.mahmomaa.assignment3.exception.BookNotFoundException;
import sheridan.mahmomaa.assignment3.model.Book;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/books")
@Tag(name = "Books API", description = "Endpoints for accessing and modifying book data")
public class BookController {

    private final BookDataLoader loader;

    public BookController(BookDataLoader loader) {
        this.loader = loader;
    }

    // -------------------- GET ALL --------------------
    @GetMapping
    @Operation(summary = "Get all books")
    public List<Book> getAllBooks() {
        return loader.getBooks();
    }

    // -------------------- GET BY ID --------------------
    @GetMapping("/{id}")
    @Operation(summary = "Get a book by ID")
    public Book getBookById(@PathVariable String id) {
        Book book = loader.getBookById(id);
        if (book == null) {
            throw new BookNotFoundException(id);
        }
        return book;
    }

    // -------------------- CREATE --------------------
    @PostMapping
    @Operation(summary = "Create a new book")
    public Book createBook(@RequestBody Book book) {
        loader.addBook(book);
        return book;
    }

    // -------------------- UPDATE --------------------
    @PutMapping("/{id}")
    @Operation(summary = "Update a book by ID")
    public Book updateBook(@PathVariable String id, @RequestBody Book updatedBook) {
        Book existing = loader.getBookById(id);
        if (existing == null) {
            throw new BookNotFoundException(id);
        }
        loader.updateBook(id, updatedBook);
        return updatedBook;
    }

    // -------------------- DELETE --------------------
    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a book by ID")
    public void deleteBook(@PathVariable String id) {
        Book existing = loader.getBookById(id);
        if (existing == null) {
            throw new BookNotFoundException(id);
        }
        loader.deleteBook(id);
    }
}


