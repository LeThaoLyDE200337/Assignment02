package controller;

import java.util.ArrayList;
import model.Book;
import model.BookDao;
import view.BookView;

public class BookController {
    private BookView view;
    private BookDao model;
    private static final String FILE_NAME = "books.txt";

    public BookController() {
        view = new BookView();
        model = new BookDao();
        model.loadFromFile(FILE_NAME);
    }

    public void run() {
        int choice;
        do {
            view.displayMenu();
            choice = view.getChoice();
            switch (choice) {
                case 1: 
                    show(); 
                    break;
                case 2: 
                    input(); 
                    break;
                case 3: 
                    find(); 
                    break;
                case 4:
                    String idUpdate = view.inputId();
                    Book b = model.updateById(idUpdate);
                    if (b != null) {
                        Book newB = view.inputBook();
                        b.setBookId(newB.getBookId());
                        b.setCategoryId(newB.getCategoryId());
                        b.setTitle(newB.getTitle());
                        b.setAuthor(newB.getAuthor());
                        b.setPrice(newB.getPrice());
                        b.setQuantity(newB.getQuantity());
                        view.showMessage("Updated successfully!");
                    } else {
                        view.showMessage("Not found!");
                    }
                    break;
                case 5: 
                    delete(); 
                    break;
            }
        } while (choice != 0);
        quit();
    }

    public void input() {
        Book b = view.inputBook();
        model.addBook(b);
        view.showMessage("Added successfully!");
    }

    public void show() {
        view.showBook(model.getList());
    }

    public void find() {
    String id = view.inputId();
    Book b = model.searchById(id);

    if (b != null) {
        view.showMessage("Found!");

        ArrayList<Book> result = new ArrayList<>();
        result.add(b);

        view.showBook(result);
    } else {
        view.showMessage("Not found!");
    }
}

    public boolean delete() {
        String id = view.inputId();
        boolean result = model.removeById(id);
        view.showMessage(result ? "Removed successfully!" : "Not found to remove!");
        return result;
    }

    public void quit() {
        model.saveToFile(FILE_NAME);
        view.showMessage("Saved and quit!");
    }
}

