package librarysystem;

public class Book {

    private String title;
    private String author;
    private int year;
    private boolean borrowed;

    public void borrow() {
        if (borrowed) {
            System.out.println("Book is already borrowed");
            return;
        }
        borrowed = true;
    }

    public void returnBook() {
        if (!borrowed) {
            System.out.println("Book is already returned");
            return;
        }
        borrowed = false;
    }

    public boolean isAvailable() {
        return !borrowed;
    }

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
        this.borrowed = false;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public boolean getBorrowed() {
        return borrowed;
    }
}