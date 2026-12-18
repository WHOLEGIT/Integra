package ui.product;

import service.CategoryService;
import service.ProductService;
import ui.ConsoleInput;

import java.util.Scanner;

public class ProductMenu {
    private final ProductService ps;
    private final Scanner scanner;
    private final ConsoleInput input;
    private final CategoryService cs;
    private final AddProductMenu addProductMenu;
    private final RemoveProductMenu removeProductMenu;
    private final FindProductMenu findProductMenu;
    private final DisplayProductsMenu displayProductsMenu;

    public ProductMenu(Scanner scanner, ConsoleInput input, CategoryService cs, ProductService ps) {
        this.ps = ps;
        this.scanner = scanner;
        this.input = input;
        this.cs = cs;
        this.addProductMenu = new AddProductMenu(scanner, input, cs, ps);
        this.removeProductMenu = new RemoveProductMenu(scanner, input, cs, ps);
        this.findProductMenu = new FindProductMenu(scanner, input, cs, ps);
        this.displayProductsMenu = new DisplayProductsMenu(scanner, input, cs, ps);
    }

    public void show() {
        while (true) {
            System.out.println("1. Add product\n2. Remove product \n3. Find product by id \n4. Display all products\n5. Back");
            int choice = input.readInt(scanner, "Select an option: ");

            switch (choice) {
                case 1 -> addProductMenu.show();
                case 2 -> removeProductMenu.show();
                case 3 -> findProductMenu.show();
                case 4 -> displayProductsMenu.show();
                case 5 -> {return;}
                default -> System.out.println("Invalid Option. Choose 1, 2 or 3");
            }
        }
    }
}

