package ui.product;

import model.Product;
import service.CategoryService;
import service.ProductService;
import ui.ConsoleInput;

import java.util.Scanner;

public class RemoveProductMenu {
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final ProductService ps;

    public RemoveProductMenu(Scanner scanner, ConsoleInput input, CategoryService cs, ProductService ps) {
        this.scanner = scanner;
        this.cs = cs;
        this.input = input;
        this.ps = ps;
    }

    public void show() {
        while (true) {
            if (ps.isEmpty()) {
                System.out.println("No products yet.");
                return;
            }
            for (Product p : ps.getAll()) {
                System.out.printf("%nID: %d | Name: %s | Quantity: %d pcs | Category: %s%n",
                        p.getId(),
                        p.getName(),
                        p.getAmount(),
                        p.getCategory().getName());
            }

            String name = input.readString(scanner, "Enter product name to remove (or 'back'): ");
            if (name.equalsIgnoreCase("back")) return;

            if (ps.removeProduct(name)) {
                System.out.println("Product removed.");
                return;
            } else {
                System.out.println("Product not found.");
            }
        }
    }
}
