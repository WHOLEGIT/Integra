package main;

import service.InventoryService;
import service.CategoryService;
import service.ProductService;
import service.SaleService;
import ui.ConsoleInput;
import ui.MainMenu;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ConsoleInput input = new ConsoleInput();
        CategoryService categoryService = new CategoryService();
        ProductService productService = new ProductService();
        InventoryService inventoryService = new InventoryService(productService);
        SaleService saleService = new SaleService();

        MainMenu mainMenu = new MainMenu(scanner, input, categoryService, productService, inventoryService, saleService);

        mainMenu.show();
    }
}
