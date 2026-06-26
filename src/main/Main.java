package main;

import controller.BookController;
import controller.CategoryController;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("===== BOOK STORE MANAGEMENT =====");
            System.out.println("1. Category management");
            System.out.println("2. Book management");
            System.out.println("0. Exit");
            System.out.print("Choices: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1:
                    new CategoryController().run();
                    break;
                case 2:
                    new BookController().run();
                    break;
            }
        } while (choice != 0);
    }
}
