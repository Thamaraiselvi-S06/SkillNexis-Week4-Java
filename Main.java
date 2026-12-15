package LibraryManagementSystem;
public class Main {
    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book(101, "Java Programming", "James");
        Book b2 = new Book(102, "Python Programming", "Guido");

        library.addBook(b1);
        library.addBook(b2);

        library.displayBooks();
    }
}
