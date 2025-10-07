package pak;

class Book {
    private int id;
    private String title, author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public String toString() {
        return "Book ID: " + id + ", Title: " + title + ", Author: " + author;
    }
}

class LibraryUser {
    private int id;
    private String name;

    public LibraryUser(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public String toString() {
        return "User ID: " + id + ", Name: " + name;
    }
}

class LibrarySystem {
    private static final int MAX_BOOKS = 100, MAX_USERS = 50;
    private Book[] books = new Book[MAX_BOOKS];
    private LibraryUser[] users = new LibraryUser[MAX_USERS];
    private int bookCount = 0, userCount = 0;

    public void addBook(String title, String author) {
        books[bookCount++] = new Book(bookCount + 1, title, author);
        System.out.println("Book added successfully.");
    }

    public void addUser(String name) {
        users[userCount++] = new LibraryUser(userCount + 1, name);
        System.out.println("User added successfully.");
    }

    public void displayBooks() {
        System.out.println("Library Books:");
        for (int i = 0; i < bookCount; i++) System.out.println(books[i]);
    }

    public void displayUsers() {
        System.out.println("Library Users:");
        for (int i = 0; i < userCount; i++) System.out.println(users[i]);
    }
}

