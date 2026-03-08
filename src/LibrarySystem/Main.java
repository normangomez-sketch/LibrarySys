package LibrarySystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Inventory inventory = new Inventory();

        while (true) {

            System.out.println("\nLibrary Menu");
            System.out.println("1. Add Book");
            System.out.println("2. Borrow Book");
            System.out.println("3. Return Book");
            System.out.println("4. Search by Title");
            System.out.println("5. Print All Books");
            System.out.println("6. Exit");

            Integer choice = readInt(scanner, "Enter choice (or q to cancel): ");

            if (choice == null) {
                continue;
            }

            switch (choice) {

                case 1:
                    addBook(scanner, inventory);
                    break;

                case 2:
                    borrowBook(scanner, inventory);
                    break;

                case 3:
                    returnBook(scanner, inventory);
                    break;

                case 4:
                    searchBook(scanner, inventory);
                    break;

                case 5:
                    inventory.printAll();
                    break;

                case 6:
                    System.out.println("Exiting program. Goodbye!");
                    return;

                default:
                    System.out.println("Invalid menu option.");
            }
        }
    }

    private static Integer readInt(Scanner scanner, String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("q")) {
                return null;
            }

            try {
                return Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println("Invalid number. Try again or type q to cancel.");
            }
        }
    }

    private static String readString(Scanner scanner, String prompt) {

        while (true) {

            System.out.print(prompt);
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("q")) {
                return null;
            }

            if (!input.trim().isEmpty()) {
                return input;
            }

            System.out.println("Invalid input. Try again or type q to cancel.");
        }
    }

    private static void addBook(Scanner scanner, Inventory inventory) {

        Integer id = readInt(scanner, "Enter ID (q to cancel): ");
        if (id == null) return;

        String title = readString(scanner, "Enter Title: ");
        if (title == null) return;

        String author = readString(scanner, "Enter Author: ");
        if (author == null) return;

        String isbn = readString(scanner, "Enter ISBN: ");
        if (isbn == null) return;

        Integer pages = readInt(scanner, "Enter Pages: ");
        if (pages == null) return;

        Integer qty = readInt(scanner, "Enter Quantity: ");
        if (qty == null) return;

        Book book = new Book(id, title, author, isbn, pages, qty);
        inventory.addBook(book);

        System.out.println("Book added to the library.");
    }

    private static void borrowBook(Scanner scanner, Inventory inventory) {

        Integer id = readInt(scanner, "Enter Book ID to borrow (q to cancel): ");
        if (id == null) return;

        if (inventory.borrowBook(id)) {
            System.out.println("Book successfully borrowed.");
        } else {
            System.out.println("Book not found or unavailable.");
        }
    }

    private static void returnBook(Scanner scanner, Inventory inventory) {

        Integer id = readInt(scanner, "Enter Book ID to return (q to cancel): ");
        if (id == null) return;

        if (inventory.returnBook(id)) {
            System.out.println("Book successfully returned.");
        } else {
            System.out.println("Book not found.");
        }
    }

    private static void searchBook(Scanner scanner, Inventory inventory) {

        String title = readString(scanner, "Enter title to search (q to cancel): ");
        if (title == null) return;

        ArrayList<Book> results = inventory.searchByTitle(title);

        if (results.isEmpty()) {
            System.out.println("No matching book found.");
        } else {
            for (Book b : results) {
                b.printBookInfo();
            }
        }
    }
}