package ui.product;

import model.Product;
import service.CategoryService;
import service.ProductService;
import ui.ConsoleInput;

import java.util.Optional;
import java.util.Scanner;

public class FindProductMenu {
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final ProductService ps;

    public FindProductMenu(Scanner scanner, ConsoleInput input, CategoryService cs, ProductService ps) {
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

            int id = input.readInt(scanner, "Enter a product's id (0 to go back): ");
            if (id == 0) return;

            Optional<Product> product = ps.findById(id);
            if (product.isPresent()) {
                Product p = product.get();
                System.out.printf("%nID: %d | Name: %s | Quantity: %d pcs | Category: %s%n",
                        p.getId(),
                        p.getName(),
                        p.getAmount(),
                        p.getCategory().getName());
                return;
            }
            System.out.println("Product not found. Try again.");
        }

    }
}
