package ui.sale;

import service.ProductService;
import service.CategoryService;
import service.InventoryService;
import service.SaleService;
import ui.ConsoleInput;
import ui.inventory.*;

import java.util.Scanner;

public class SaleMainMenu {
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
    private final SalesMenu salesMenu;
    private final SalesHistoryMenu salesHistoryMenu;


    public SaleMainMenu(Scanner scanner, ProductService ps, CategoryService cs, ConsoleInput input, InventoryService is, SaleService ss) {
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
        this.salesMenu = new SalesMenu(scanner, input, ps, ss);
        this.salesHistoryMenu = new SalesHistoryMenu(scanner, input, ss);
    }

    public void show() {
        System.out.println("1. Create a sale\n2. Sales History\n3. Back");
        int choice = input.readInt(scanner, "Select an option: ");

        switch (choice) {
            case 1 -> salesMenu.show();
            case 2 -> salesHistoryMenu.show();
            case 3 -> {return;}
            default -> System.out.println("Invalid option. Choose 1, 2 or 3");
        }
    }
}