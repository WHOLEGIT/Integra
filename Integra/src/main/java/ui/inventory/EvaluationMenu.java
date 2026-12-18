package ui.inventory;

import model.Product;
import service.CategoryService;
import service.InventoryService;
import service.ProductService;
import ui.ConsoleInput;

import java.util.List;
import java.util.Scanner;

public class EvaluationMenu {
    private final ProductService ps;
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final InventoryService is;

    public EvaluationMenu(Scanner scanner, ProductService ps, CategoryService cs, ConsoleInput input, InventoryService is) {
        this.ps = ps;
        this.scanner = scanner;
        this.input = input;
        this.cs = cs;
        this.is = is;
    }

    public void show() {
            if (ps.isEmpty()) {
                System.out.println("No products yet.");
                return;
            }

            System.out.println("\n========== INVENTORY EVALUATION ==========\n");

            System.out.printf("%-30s %s%n",
                    "Total inventory cost:",
                    is.costValueOfInventory() + " UZS");

            System.out.printf("%-30s %s%n",
                    "Potential selling revenue:",
                    is.retailValueOfInventory() + " UZS");

            System.out.println("\n==========================================");
    }
}