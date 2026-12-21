package librarysystem;

public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("The Hobbit", "J.R.R.Tolkien", 1937);
        Book book2 = new Book("Shadow Slave", "Guiltythree", 2022);
        Book book3 = new Book("The Book of Bill", "Alex Hirsch", 2024);

        System.out.println("Testing the system");
        book1.borrow();
        book1.borrow();
        System.out.println(book1.getBorrowed()
                + " means the book is borrowed");
        book1.returnBook();
        book1.returnBook();
        System.out.println();


        if (book1.isAvailable()) {
            System.out.println(book1.getTitle()
                    + " is available");
            System.out.println(book1.getAuthor()
                    + " the author");
            System.out.println(book1.getYear()
                    + " year created");
            System.out.println(book1.getBorrowed()
                    + " means the book is not borrowed");
            System.out.println();
        }
        if (book2.isAvailable()) {
            System.out.println(book2.getTitle()
                    + " is available");
            System.out.println(book2.getAuthor()
                    + " the author");
            System.out.println(book2.getYear()
                    + " year created");
            System.out.println(book2.getBorrowed()
                    + " means the book is not borrowed");
            System.out.println();
        }
        if (book3.isAvailable()) {
            System.out.println(book3.getTitle()
                    + " is available");
            System.out.println(book3.getAuthor()
                    + " the author");
            System.out.println(book3.getYear()
                    + " year created");
            System.out.println(book3.getBorrowed()
                    + " means the book is not borrowed");
            System.out.println();
        }
    }
}
