package ui.product;

import model.Product;
import service.CategoryService;
import service.ProductService;
import ui.ConsoleInput;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class DisplayProductsMenu {
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final ProductService ps;

    public DisplayProductsMenu(Scanner scanner, ConsoleInput input, CategoryService cs, ProductService ps) {
        this.scanner = scanner;
        this.cs = cs;
        this.input = input;
        this.ps = ps;
    }


    public void show() {
        List<Product> products = ps.getAll();

        if (products.isEmpty()) {
            System.out.println("\n========== PRODUCT CATALOG ==========");
            System.out.println("       No products available.");
            System.out.println("======================================");
            return;
        }

        System.out.println("\n============================== PRODUCT CATALOG ==============================\n");

        System.out.printf("%-6s %-25s %-15s %-15s %-15s%n",
                "ID", "NAME", "QUANTITY", "CATEGORY", "SELLING PRICE");

        System.out.println("----------------------------------------------------------------------------");

        for (Product p : products) {
            System.out.printf("%-6d %-25s %-15d %-15s %-15s%n",
                    p.getId(),
                    p.getName(),
                    p.getAmount(),
                    p.getCategory().getName(),
                    p.getRetailPrice().toPlainString() + " UZS");
        }

        System.out.println("----------------------------------------------------------------------------");
        System.out.printf("Total products: %d%n", products.size());
        System.out.println("============================================================================");
    }

}
