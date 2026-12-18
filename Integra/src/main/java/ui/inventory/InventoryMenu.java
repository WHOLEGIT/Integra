package ui.inventory;

import service.ProductService;
import service.CategoryService;
import service.InventoryService;
import ui.ConsoleInput;
import java.util.Scanner;

public class InventoryMenu {
    private final ProductService ps;
    private final InventoryService is;
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final RestockMenu restockMenu;
    private final RemoveStockMenu removeStockMenu;
    private final LowStockMenu lowStockMenu;
    private final OutOfStockMenu outOfStockMenu;
    private final EvaluationMenu evaluationMenu;

    public InventoryMenu(Scanner scanner, ProductService ps, CategoryService cs, ConsoleInput input, InventoryService is) {
        this.ps = ps;
        this.scanner = scanner;
        this.input = input;
        this.cs = cs;
        this.is = is;
        this.restockMenu = new RestockMenu(scanner, ps, cs, input, is);
        this.removeStockMenu = new RemoveStockMenu(scanner, ps, cs, input, is);
        this.lowStockMenu = new LowStockMenu(scanner, ps, cs, input, is);
        this.outOfStockMenu = new OutOfStockMenu(scanner, ps, cs, input, is);
        this.evaluationMenu = new EvaluationMenu(scanner, ps, cs, input, is);
    }

    public void show() {
        while (true) {
            System.out.println("1. Restock Product\n2. Remove stock\n3. Low stock products\n4. Out of Stock products\n5. Get Inventory evaluation\n6. Back");
            int choice = input.readInt(scanner, "Select an option: ");

            switch (choice) {
                case 1 -> restockMenu.show();
                case 2 -> removeStockMenu.show();
                case 3 -> lowStockMenu.show();
                case 4 -> outOfStockMenu.show();
                case 5 -> evaluationMenu.show();
                case 6 -> {return;}
                default -> System.out.println("Invalid Option. Choose 1, 2, 3 or 4");
            }
        }
    }
}
