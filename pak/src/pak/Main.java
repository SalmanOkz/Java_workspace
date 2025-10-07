package pak;

public class Main {
    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        library.addBook("The Catcher in the Rye", "J.D. Salinger");
        library.addBook("To Kill a Mockingbird", "Harper Lee");
        library.addUser("Alice Johnson");
        library.addUser("Bob Smith");
        library.displayBooks();
        library.displayUsers();
 
    }
}