package LibraryManagementSystem;


import java.util.ArrayList;
import java.io.FileWriter;
import java.io.IOException;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully!");
        saveToFile(book);
    }

    void displayBooks() {
        System.out.println("\nLibrary Books:");

        for(Book book : books) {
            book.displayBook();
            System.out.println();
        }
    }

    void saveToFile(Book book) {
        try {
            FileWriter writer = new FileWriter("books.txt", true);

            writer.write(book.bookId + "," + book.bookName + "," + book.author + "\n");

            writer.close();

            System.out.println("Book Saved to File!");
        }
        catch(IOException e) {
            System.out.println("File Error!");
        }
    }
}
