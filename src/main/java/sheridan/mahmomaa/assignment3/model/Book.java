package sheridan.mahmomaa.assignment3.model;

public class Book {

    private String itemId;
    private String isbn;
    private String bookTitle;
    private int pageCount;
    private boolean isAvailable;
    private double lateFeeUsd;

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public void setBookTitle(String bookTitle) {
        this.bookTitle = bookTitle;
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void setAvailable(boolean available) {
        isAvailable = available;
    }

    public double getLateFeeUsd() {
        return lateFeeUsd;
    }

    public void setLateFeeUsd(double lateFeeUsd) {
        this.lateFeeUsd = lateFeeUsd;
    }
}

