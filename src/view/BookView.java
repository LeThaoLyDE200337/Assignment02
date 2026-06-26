package view;

import model.Book;
import java.util.ArrayList;
import java.util.Scanner;

public class BookView {
    private Scanner sc = new Scanner(System.in);

    public void displayMenu() {
        System.out.println("===== BOOK MANAGEMENT =====");
        System.out.println("1. Display list");
        System.out.println("2. Add book");
        System.out.println("3. Search by ID");
        System.out.println("4. Edit book");
        System.out.println("5. Delete book");
        System.out.println("0. Exit");
    }

    public Book inputBook() {
        System.out.print("Input new book ID: ");
        String id = sc.nextLine();
        System.out.print("Input category ID: ");
        String catId = sc.nextLine();
        System.out.print("Input title: ");
        String title = sc.nextLine();
        System.out.print("Input author: ");
        String author = sc.nextLine();
        System.out.print("Input price: ");
        double price = Double.parseDouble(sc.nextLine());
        System.out.print("Input quantity: ");
        int qty = Integer.parseInt(sc.nextLine());
        return new Book(id, catId, title, author, price, qty);
    }

    public String inputName() {
        System.out.print("Input title: ");
        return sc.nextLine();
    }

    public String inputId() {
        System.out.print("Input book ID: ");
        return sc.nextLine();
    }

    public void showBook(ArrayList<Book> list) {
    System.out.println("+------------+--------------+--------------------------+----------------------+----------+----------+");
    System.out.printf("| %-10s | %-12s | %-24s | %-20s | %-8s | %-8s |%n",
            "Book ID", "Category ID", "Title", "Author", "Price", "Quantity");
    System.out.println("+------------+--------------+--------------------------+----------------------+----------+----------+");
    for (Book b : list) {
        System.out.printf("| %-10s | %-12s | %-24s | %-20s | %-8.1f | %-8d |%n",
                b.getBookId(), b.getCategoryId(), b.getTitle(), b.getAuthor(), b.getPrice(), b.getQuantity());
    }
    System.out.println("+------------+--------------+--------------------------+----------------------+----------+----------+");
}  

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public int getChoice() {
        System.out.print("Your choice: ");
        return Integer.parseInt(sc.nextLine());
    }
}
