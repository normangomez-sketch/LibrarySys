package LibrarySystem;

public class Book {

    private int id;
    private String title;
    private String author;
    private String isbn;
    private int numberOfPages;
    private int quantity;

    // Default constructor
    public Book() {
        id = 0;
        title = "";
        author = "";
        isbn = "";
        numberOfPages = 0;
        quantity = 0;
    }

    // Parameterized constructor
    public Book(int id, String title, String author, String isbn, int numberOfPages, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.numberOfPages = numberOfPages;
        this.quantity = quantity;
    }

    // Getters
    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getNumberOfPages() { return numberOfPages; }
    public int getQuantity() { return quantity; }

    // Setters
    public void setId(int id) { this.id = id; }
    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
    public void setNumberOfPages(int numberOfPages) { this.numberOfPages = numberOfPages; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public void increaseQuantity() {
        quantity++;
    }

    public void decreaseQuantity() {
        quantity--;
    }

    public void printBookInfo() {
        System.out.println("ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("ISBN: " + isbn);
        System.out.println("Pages: " + numberOfPages);
        System.out.println("Available Quantity: " + quantity);
        System.out.println("----------------------------");
    }
}