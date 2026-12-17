package system_desing;

import java.util.Arrays;

/** A library that keeps books in insertion order. */
public class Library {
    protected String libraryName;
    private Book[] books = new Book[0];

    /** @param libraryName name displayed above the collection */
    public Library(String libraryName) {
        this.libraryName = libraryName;
    }

    /**
     * Adds a book to the collection.
     * @param book book to store
     * @throws IllegalArgumentException if book is null
     */
    public void addBook(Book book) {
        if (book == null) {
            throw new IllegalArgumentException("Book is required");
        }
        books = Arrays.copyOf(books, books.length + 1);
        books[books.length - 1] = book;
    }

    /** Prints the library name and all books. Uses package-private access. */
    void showBooks() {
        System.out.println(libraryName);
        for (Book book : books) {
            System.out.println(book.getTitle() + " by " + book.getAuthor()
                    + " - " + book.getPrice() + " AMD");
        }
    }
}
