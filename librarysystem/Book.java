package librarysystem;

public class Book {

    // Book attributes
    private String title;
    private String author;
    private int year;
    private Status status;
    // Count the total number of created books
    private static int bookCount = 0;

    // Borrow the book if it is available
    public void borrow() {
        if (status != Status.AVAILABLE) {
            System.out.println("The book is not available");
            return;
        }
        status = Status.BORROWED;
    }

    // Return the book if it is borrowed
    public void returnBook() {
        if (status != Status.BORROWED) {
            System.out.println("The book is not borrowed");
            return;
        }
        status = Status.AVAILABLE;
        System.out.println("The book has been returned");
    }

    // Reserve the book if it is available
    public void reserve() {
        if (status != Status.AVAILABLE) {
            System.out.println("The book is not available");
            return;
        }
        status = Status.RESERVED;
    }

    // Cancel the reservation if the book is reserved
    public void cancelReservation() {
        if (status != Status.RESERVED) {
            System.out.println("The book is not reserved");
            return;
        }
        status = Status.AVAILABLE;
    }

    // Check if the book is available
    public boolean isAvailable() {
        return status == Status.AVAILABLE;
    }

    // Check if the book is borrowed
    public boolean getBorrowed() {
        return status == Status.BORROWED;
    }

    // Check if the book is reserved
    public boolean isReserved() {
        return status == Status.RESERVED;
    }

    // Constructor
    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.status = Status.AVAILABLE;
        bookCount++;
    }

    // Get the book title
    public String getTitle() {
        return title;
    }

    // Get the book author
    public String getAuthor() {
        return author;
    }

    // Get the publication year
    public int getYear() {
        return year;
    }

    // Get the current book status
    public Status getStatus() {
        return status;
    }

    // Get the book count
    public static int getBookCount() {
        return bookCount;
    }

    // Return the book information as a readable string
    @Override
    public String toString() {
        return title + " - " + author + " - " + year + " - " + status;
    }
}
