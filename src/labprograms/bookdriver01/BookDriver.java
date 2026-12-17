package labprograms.bookdriver01;

class Book {
    //instance variable
    int bookId;
    String bookName;
    String author;
    double price;

    // 1.default constructor
    Book() {
        bookId = 101;
        bookName = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    //2.parameterized constructor (4 parameters)
    Book(int bookId, String bookName, String author, double price) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }
    //3.overloading constructor (3parameters)
    Book(int bookId, String bookName) {
        this.bookId = bookId;
        this.bookName = bookName;

    }
    //4.
    Book(int bookId, String bookName, String author) {
        this.bookId = bookId;
        this.bookName = bookName;
        this.author = author;
        this.price = price;
    }
    //v
    void display(){
        System.out.println("Book Id : "+bookId);
        System.out.println("Book Name : "+bookName);
        System.out.println("Author : "+author);
        System.out.println("price : "+price);
        System.out.println("------------------------------");

    }


}

public class BookDriver {
    public static void main(String[] args){
        Book b1 =new Book();
        Book b2=new Book(102,"Java programming","james " );
        Book b3=new Book(104 ,"python programming");
        Book b4=new Book(104,"effective java","joshua bloch");
        b1.display();
        b2.display();
        b3.display();
        b4.display();

    }
}
