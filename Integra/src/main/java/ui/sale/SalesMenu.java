package ui.sale;

// SalesMenu.java
import model.Product;
import model.sales.Sale;
import model.sales.SaleItem;
import service.ProductService;
import service.SaleService;
import ui.ConsoleInput;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class SalesMenu {
    private final Scanner scanner;
    private final ConsoleInput input;
    private final ProductService ps;
    private final SaleService ss;

    public SalesMenu(Scanner scanner, ConsoleInput input, ProductService ps, SaleService ss) {
        this.scanner = scanner;
        this.input = input;
        this.ps = ps;
        this.ss = ss;
    }

    public void show() {
        if (ps.isEmpty()) {
            System.out.println("No products yet.");
            return;
        }

        System.out.println("\n===== CREATE A SALE =====");
        for (Product p : ps.getAll()) {
            System.out.println(p.getId() + ". " + p.getName() + " - "
                    + p.getAmount() + " pcs - " + p.getRetailPrice() + " UZS");
        }

        List<SaleItem> cart = new ArrayList<>();

        while (true) {
            int id = input.readInt(scanner, "\nProduct id (0 to finish): ");
            if (id == 0) break;

            Optional<Product> found = ps.findById(id);
            if (found.isEmpty()) {
                System.out.println("Product not found.");
                continue;
            }

            Product product = found.get();
            int available = product.getAmount() - quantityInCart(cart, product);
            if (available <= 0) {
                System.out.println("No more stock available for this product.");
                continue;
            }

            int qty = input.readInt(scanner, "Quantity (available " + available + "): ");
            if (qty <= 0 || qty > available) {
                System.out.println("Invalid quantity.");
                continue;
            }

            SaleItem item = new SaleItem(product, qty);
            cart.add(item);
            System.out.println("Added: " + product.getName() + " x" + qty
                    + " = " + item.getTotal() + " UZS");
        }

        if (cart.isEmpty()) {
            System.out.println("Cart is empty. Sale cancelled.");
            return;
        }

        System.out.println("\n------- RECEIPT -------");
        BigDecimal total = BigDecimal.ZERO;
        for (SaleItem item : cart) {
            System.out.printf("%-25s x%-4d %s%n",
                    item.getProduct().getName(), item.getQuantity(), item.getTotal());
            total = total.add(item.getTotal());
        }
        System.out.println("Total: " + total + " UZS");

        int choice = input.readInt(scanner, "\n1. Confirm\n2. Cancel\nSelect: ");
        if (choice == 1) {
            try {
                Sale sale = ss.completeSale(cart);
                System.out.println("Sale #" + sale.getId() + " completed.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } else {
            System.out.println("Sale cancelled.");
        }
    }

    private int quantityInCart(List<SaleItem> cart, Product product) {
        int total = 0;
        for (SaleItem item : cart) {
            if (item.getProduct().getId() == product.getId()) {
                total += item.getQuantity();
            }
        }
        return total;
    }
}
