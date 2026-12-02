class Book {
    int bookId;
    String title;
    String author;
    double price;
    static int tcount = 0; 

    Book(int bookId, String title, String author, double price) {
        this.bookId = bookId;
        this.title = title;
        this.author = author;
        this.price = price;
        Book.tcount++; 
    }

    void display() { 
        
        System.out.println("ID: " + bookId + " | Title: " + title + " | Author: " + author + " | Price: " + price);
    }

    boolean search(int searchId) {
        return this.bookId == searchId; 
    }

    boolean search(String searchTitle) {
        return this.title.equalsIgnoreCase(searchTitle); 
    }

    Book getCostly(Book nextBook) {
        if (this.price > nextBook.price) {
            return this;
        } else {
            return nextBook; 
        }
    }
}

public class BookDemo {
    public static void main(String args[]) {
        Book b1 = new Book(135, "Life of Yogi", "Yogananda", 250);
        Book b2 = new Book(197, "Wuthering Heights", "Emily Bronte", 375);
        Book b3 = new Book(65, "The great gatsby", "Scott F", 410);

        System.out.println("--- All Books ---");
        b1.display();
        b2.display();
        b3.display();

        System.out.println("\n--- Searching by ID ---");
        int targetId = 135; 
        if (b1.search(targetId)) {
            b1.display();
        } else if (b2.search(targetId)) {
            b2.display();
        } else if (b3.search(targetId)) {
            b3.display();
        } else {
            System.out.println("Book id not found");
        }

        System.out.println("\n--- Searching by Title ---");
        String searchT = "Life of yogi";
        if (b1.search(searchT)) {
            b1.display();
        } else if (b2.search(searchT)) {
            b2.display();
        } else if (b3.search(searchT)) {
            b3.display();
        } else {
            System.out.println("Book title not found");
        }

        System.out.println("\n--- Price Comparison ---");
        Book expensive = b1.getCostly(b2);
        System.out.print("The costly item is -> ");
        expensive.display();
    }
}
