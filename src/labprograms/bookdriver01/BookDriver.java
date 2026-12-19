package labprograms.bookdriver01;

class Book {
    //intance variables
    int bookId;
    String bookName;
    String author;
    double price;

    //1. default Constructor
    Book() {
        bookId = 101;
        bookName = "unknown";
        author = "unknown";
        price = 0.0;
    }

    //2. parameterized constructor (4 parameters)
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }

    //3. overload constructor (2 parameters)
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = 0.0;
    }

    //4.Display method
    void display() {
        System.out.println("BookId   : " + bookId);
        System.out.println("BookName : " + bookName);
        System.out.println("Author   : " + author);
        System.out.println("Price    : " + price);
        System.out.println("---------------");
    }

}

public class BookDriver {
    static void main() {
        Book b1 = new Book();

        b1.display();
    }


}
