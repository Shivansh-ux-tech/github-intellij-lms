package library;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class LibraryManager {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<IssuedBook> issuedBooks = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public ArrayList<Book> getAvailableBooks() {
        ArrayList<Book> available = new ArrayList<>();
        for (Book book : books) {
            if (!book.isIssued()) available.add(book);
        }
        return available;
    }

    public ArrayList<IssuedBook> getIssuedBooks() {
        return issuedBooks;
    }

    public String issueBook(String bookId, String student) {
        for (Book book : books) {
            if (book.getId().equals(bookId) && !book.isIssued()) {
                book.setIssued(true);
                IssuedBook ib = new IssuedBook(book, student, LocalDateTime.now());
                issuedBooks.add(ib);
                return "Book Issued Successfully!";
            }
        }
        return "Book not available!";
    }

    public String returnBook(String bookId) {
        for (IssuedBook ib : issuedBooks) {
            if (ib.getBook().getId().equals(bookId) && ib.getReturnDate() == null) {
                ib.setReturnDate(LocalDateTime.now());
                ib.getBook().setIssued(false);
                return "Book Returned! Fine: " + ib.calculateFine();
            }
        }
        return "Invalid Return!";
    }
}
