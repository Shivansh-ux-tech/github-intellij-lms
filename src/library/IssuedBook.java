package library;

import java.time.LocalDateTime;

public class IssuedBook {

    private Book book;
    private String issuedTo;
    private LocalDateTime issueDate;
    private LocalDateTime returnDate;

    public IssuedBook(Book book, String issuedTo, LocalDateTime issueDate) {
        this.book = book;
        this.issuedTo = issuedTo;
        this.issueDate = issueDate;
    }

    public Book getBook() { return book; }
    public String getIssuedTo() { return issuedTo; }
    public LocalDateTime getIssueDate() { return issueDate; }
    public LocalDateTime getReturnDate() { return returnDate; }

    public void setReturnDate(LocalDateTime returnDate) { this.returnDate = returnDate; }

    public long calculateFine() {
        if (returnDate == null) return 0;

        long days = java.time.Duration.between(issueDate, returnDate).toDays();
        long freeDays = 7;
        long finePerDay = 10;

        return days > freeDays ? (days - freeDays) * finePerDay : 0;
    }

    @Override
    public String toString() {
        return book.getTitle() + " issued to " + issuedTo +
                " on " + issueDate +
                (returnDate != null ? " | Returned: " + returnDate +
                        " | Fine: " + calculateFine() : "");
    }
}
