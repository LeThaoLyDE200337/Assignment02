package view;

import model.Category;
import java.util.ArrayList;
import java.util.Scanner;

public class CategoryView {
    private Scanner sc = new Scanner(System.in);

    public void displayAll() {
        System.out.println("===== CATEGORY MANAGEMENT =====");
        System.out.println("1. Display list");
        System.out.println("2. Add category");
        System.out.println("3. Search by ID");
        System.out.println("4. Edit category");
        System.out.println("5. Delete category");
        System.out.println("0. Exit");
    }

    public Category inputCategory() {
        System.out.print("Input new category ID: ");
        String id = sc.nextLine();
        System.out.print("Input new category name: ");
        String name = sc.nextLine();
        System.out.print("Input new description: ");
        String desc = sc.nextLine();
        return new Category(id, name, desc);
    }

    public String inputId() {
        System.out.print("Input new category ID: ");
        return sc.nextLine();
    }

    public void showCategory(Category c) {
    System.out.println("+--------------+----------------------+----------------------+");
    System.out.printf("| %-12s | %-20s | %-20s |\n",
            "ID", "NAME", "DESCRIPTION");
    System.out.println("+--------------+----------------------+----------------------+");

    System.out.printf("| %-12s | %-20s | %-20s |\n",
            c.getCategoryId(),
            c.getCategoryName(),
            c.getDescription());

    System.out.println("+--------------+----------------------+----------------------+");
}
    
    public void showCategoryName(ArrayList<Category> list) {

    System.out.println("+--------------+----------------------+----------------------+");
    System.out.printf("| %-12s | %-20s | %-20s |\n",
            "ID", "Name", "Description");
    System.out.println("+--------------+----------------------+----------------------+");

    for (Category c : list) {
        System.out.printf("| %-12s | %-20s | %-20s |\n",
                c.getCategoryId(),
                c.getCategoryName(),
                c.getDescription());
    }

    System.out.println("+--------------+----------------------+----------------------+");
    } 
  

    public void showMessage(String msg) {
        System.out.println(msg);
    }

    public int getChoice() {
        System.out.print("Your choice: ");
        int choice = Integer.parseInt(sc.nextLine());
        return choice;
    }
}
