class Book {
    private static int totalBooks = 0;

    static {
        System.out.println("Library Book Management System is ready.");
    }

    private final String isbn;
    private final String title;
    private final String author;

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        totalBooks++;
    }

    void display() {
        System.out.println("ISBN: " + isbn + " | Title: " + title + " | Author: " + author);
    }

    static int getTotalBooks() {
        return totalBooks;
    }
}

public class Q08_LibraryManagementSystem {
    public static void main(String[] args) {
        Book b1 = new Book("ISBN101", "Java Basics", "James");
        Book b2 = new Book("ISBN102", "Python Guide", "Guido");
        Book b3 = new Book("ISBN103", "Data Structures", "Mark");
        Book b4 = new Book("ISBN104", "Operating Systems", "Abraham");

        b1.display();
        b2.display();
        b3.display();
        b4.display();

        System.out.println("Total Books: " + Book.getTotalBooks());
    }
}
