package controller;

import model.Category;
import model.CategoryDao;
import view.CategoryView;

public class CategoryController {
    private CategoryView view;
    private CategoryDao model;
    private static final String FILE_NAME = "categories.txt";

    public CategoryController() {
        view = new CategoryView();
        model = new CategoryDao();
        model.loadFromFile(FILE_NAME);
    }

    public void run() {
        int choice;
        do {
            view.displayAll();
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
                    Category c = model.updateById(idUpdate);
                    if (c != null) {
                        Category newC = view.inputCategory();
                        c.setCategoryId(newC.getCategoryId());       
                        c.setCategoryName(newC.getCategoryName());
                        c.setDescription(newC.getDescription());
                        view.showMessage("Update successfully!");
                    } else {
                        view.showMessage("Not found!");
                    }
                    break;
                case 5: 
                    delete(); 
                    break;
            }
        } while (choice != 0);
        model.saveToFile(FILE_NAME);
    }

    public void input() {
        Category c = view.inputCategory();
        model.addCategory(c);
        view.showMessage("Added successfully!");
    }

    public void show() {
        view.showCategoryName(model.getList());
    }

    public void find() {
    String id = view.inputId();
    Category c = model.searchById(id);
    
    if (c != null) {
        view.showMessage("Found!");
        view.showCategory(c);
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
}
