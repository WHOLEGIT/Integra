package ui;

import service.CategoryService;
import service.InventoryService;
import service.ProductService;
import service.SaleService;
import ui.inventory.InventoryMenu;
import ui.product.ProductMenu;
import ui.sale.SaleMainMenu;
import ui.sale.SalesMenu;

import java.util.Scanner;

public class MainMenu {
    private final ProductMenu productMenu;
    private final InventoryMenu inventoryMenu;
    private final SaleMainMenu saleMainMenu;
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final ProductService ps;
    private final InventoryService is;
    private final SaleService ss;

    public MainMenu(Scanner scanner, ConsoleInput input, CategoryService cs, ProductService ps, InventoryService is, SaleService ss) {
        this.productMenu = new ProductMenu(scanner, input, cs, ps);
        this.inventoryMenu = new InventoryMenu(scanner, ps, cs, input, is);
        this.ss = ss;
        this.saleMainMenu = new SaleMainMenu(scanner, ps, cs, input, is, ss);
        this.scanner = scanner;
        this.input = input;
        this.cs = cs;
        this.ps = ps;
        this.is = is;
    }

    public void show() {
        while (true) {
            System.out.print("""
        =================================
           CLOTHING STORE MANAGEMENT
        =================================

        1. Manage Products
        2. Manage Inventory
        3. Manage Sales
        4. Exit

        Select an option:\s""");

        int choice = input.readInt(scanner, "");

        switch (choice) {
            case 1 -> productMenu.show();
            case 2 -> inventoryMenu.show();
            case 3 -> saleMainMenu.show();
            case 4 -> {return;}
            default -> System.out.println("Invalid Option. Choose 1, 2, 3 or 4");
        }
        }
    }
}
