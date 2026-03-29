package sheridan.mahmomaa.assignment3.exception;

public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String id) {
        super("Book with ID " + id + " not found.");
    }
}
