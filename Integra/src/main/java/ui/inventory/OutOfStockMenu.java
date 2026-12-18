package ui.inventory;

import model.Product;
import service.CategoryService;
import service.InventoryService;
import service.ProductService;
import ui.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class OutOfStockMenu {
    private final ProductService ps;
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final InventoryService is;

    public OutOfStockMenu(Scanner scanner, ProductService ps, CategoryService cs, ConsoleInput input, InventoryService is) {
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

            System.out.println("Out of stock products: \n");

            List<Product> outOfStockProducts = is.getOutOfStockProducts();

            if (outOfStockProducts.isEmpty()) {
                System.out.println("No out of stock products found");
                return;
            }

            System.out.printf("%-25s %-15s %-20s%n",
                    "PRODUCT", "QUANTITY", "CATEGORY");

            System.out.println("-----------------------------------------------");

            for (Product product : outOfStockProducts) {
                System.out.printf("%-25s %-15d %-20s%n",
                        product.getName(),
                        product.getAmount(),
                        product.getCategory());
            }
            return;
        }
    }
}
