package librarysystem;

import java.time.LocalDate;

public class Loan {
    private Book book;
    private String borrowerName;
    private LocalDate loanDate;

    public Loan(Book book, String borrowerName) {
        this.book = book;
        this.borrowerName = borrowerName;
        this.loanDate = LocalDate.now();
    }
}

