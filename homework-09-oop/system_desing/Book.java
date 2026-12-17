package system_desing;

/** A book with an editable title, author and price. */
public class Book {
    private String title;
    private String author;
    private double price;

    /**
     * Creates a book.
     * @param title book title
     * @param author author's name
     * @param price initial price
     */
    public Book(String title, String author, double price) {
        this.title = title;
        this.author = author;
        this.price = price;
    }

    /** @return the book title */
    public String getTitle() {
        return title;
    }

    /** @param title new book title */
    public void setTitle(String title) {
        this.title = title;
    }

    /** @return the author's name */
    public String getAuthor() {
        return author;
    }

    /** @param author new author name */
    public void setAuthor(String author) {
        this.author = author;
    }

    /** @return the current price */
    public double getPrice() {
        return price;
    }

    /** @param price new price */
    public void setPrice(double price) {
        this.price = price;
    }
}
