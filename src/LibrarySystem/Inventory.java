package LibrarySystem;

import java.util.ArrayList;

public class Inventory {

    private ArrayList<Book> books;

    public Inventory() {
        books = new ArrayList<>();
    }

    public boolean addBook(Book book) {

        for (Book b : books) {
            if (b.getId() == book.getId()) {
                b.setQuantity(b.getQuantity() + book.getQuantity());
                return true;
            }
        }

        books.add(book);
        return true;
    }

    public boolean borrowBook(int id) {

        for (Book b : books) {

            if (b.getId() == id) {

                if (b.getQuantity() > 0) {
                    b.decreaseQuantity();
                    return true;
                } else {
                    return false;
                }
            }
        }

        return false;
    }

    public boolean returnBook(int id) {

        for (Book b : books) {

            if (b.getId() == id) {
                b.increaseQuantity();
                return true;
            }
        }

        return false;
    }

    public void printAll() {

        if (books.isEmpty()) {
            System.out.println("Library inventory is empty.");
            return;
        }

        for (Book b : books) {
            b.printBookInfo();
        }
    }

    public ArrayList<Book> searchByTitle(String title) {

        ArrayList<Book> results = new ArrayList<>();

        for (Book b : books) {

            if (b.getTitle().toLowerCase().contains(title.toLowerCase())) {
                results.add(b);
            }
        }

        return results;
    }
}