package ui.product;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

import model.Category;
import service.ProductService;
import service.CategoryService;
import ui.ConsoleInput;

public class AddProductMenu {
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final ProductService ps;

    public AddProductMenu(Scanner scanner, ConsoleInput input, CategoryService cs, ProductService ps) {
        this.scanner = scanner;
        this.cs = cs;
        this.input = input;
        this.ps = ps;
    }

    public void show() {
        while (true) {
            try {
                String name = input.readString(scanner, "Enter name (or 'back' to cancel): ");
                if (name.equalsIgnoreCase("back")) {
                    return;
                }

                BigDecimal costPrice = input.readBigDecimal(scanner, "Enter cost price: ");
                BigDecimal retailPrice = input.readBigDecimal(scanner, "Enter retail price: ");
                int amount = input.readInt(scanner, "Enter amount: ");

                List<Category> categories = cs.getAllCategories();
                System.out.println("Categories:");
                for (int i = 0; i < categories.size(); i++) {
                    System.out.println((i + 1) + ". " + categories.get(i).getName());
                }

                int choice = input.readInt(scanner, "Choose category: ");
                if (choice < 1 || choice > categories.size()) {
                    throw new IllegalArgumentException("Invalid category number");
                }
                Category category = categories.get(choice - 1);

                ps.addProduct(name, costPrice, retailPrice, amount, category);
                System.out.println("Product added!");
                return;
            } catch (IllegalArgumentException e) {
                System.out.println("Error:" + e.getMessage());
            }
        }
    }
}
