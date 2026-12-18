package ui.inventory;

import model.Product;
import service.CategoryService;
import service.InventoryService;
import service.ProductService;
import ui.ConsoleInput;

import java.util.Optional;
import java.util.Scanner;

public class RestockMenu {
    private final ProductService ps;
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final InventoryService is;

    public RestockMenu(Scanner scanner, ProductService ps, CategoryService cs, ConsoleInput input, InventoryService is) {
        this.ps = ps;
        this.scanner = scanner;
        this.input = input;
        this.cs = cs;
        this.is = is;
    }

    public void show() {
        while (true) {
            if (ps.isEmpty()) {
                System.out.println("No products yet.");
                return;
            }

            int id  = input.readInt(scanner, "Enter product id (0 to go back): ");
            Optional<Product> found = ps.findById(id);

            if (id == 0) {
                return;
            }
            if (found.isEmpty()) {
                System.out.println("Product not found");
                return;
            }

            Product product = found.get();
            System.out.println("Product: " + product.getName() + " - " + product.getCategory());
            System.out.println("Current stock: " + product.getAmount());
            System.out.println();

            int quantity = input.readInt(scanner, "Quantity to add: ");

            try {
                product.increaseAmount(quantity);
                System.out.println("Restocked. New stock: " + product.getAmount());
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
