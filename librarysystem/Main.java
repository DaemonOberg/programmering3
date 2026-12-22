package librarysystem;

public class Main {
    public static void main(String[] args) {

        Book book1 = new Book("The Hobbit", "J.R.R.Tolkien", 1937);
        Book book2 = new Book("Shadow Slave", "Guiltythree", 2022);
        Book book3 = new Book("The Book of Bill", "Alex Hirsch", 2024);

        System.out.println("Testing the system");
        book1.borrow();
        book1.borrow();
        System.out.println(book1.getBorrowed() + " means the book is borrowed");
        book1.returnBook();
        book1.returnBook();
        System.out.println("Borrowed: " + book1.getBorrowed());
        book1.reserve();
        book1.reserve();
        System.out.println(book1.isReserved() + " means the book has been reserved");
        System.out.println(Book.getBookCount() + " is the book count");
        System.out.println();

        System.out.println(book1);
        System.out.println();
        System.out.println(book2);
        System.out.println();
        System.out.println(book3);
    }
}
