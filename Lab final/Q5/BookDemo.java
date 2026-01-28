class Book {
    int bookId;
    String title;
    double price;

    Book(int id, String t, double p) {
        bookId = id;
        title = t;
        price = p;
    }

    void display() {
        System.out.println("ID: " + bookId + ", Title: " + title + ", Price: " + price);
    }
}

public class BookDemo {
    public static void main(String[] args) {
        Book[] books = {
            new Book(101, "Java Basics", 450),
            new Book(102, "C++ Programming", 600),
            new Book(103, "Python Guide", 550),
            new Book(104, "Data Structures", 700),
            new Book(105, "Algorithms", 500)
        };

        System.out.println("Books with price > 500:");
        for(Book b : books) {
            if(b.price > 500) b.display();
        }

        double total = 0;
        for(Book b : books) total += b.price;
        System.out.println("Average Price: " + total / books.length);
    }
}
