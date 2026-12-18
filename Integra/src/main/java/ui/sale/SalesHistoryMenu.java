package ui.sale;

// SalesHistoryMenu.java (keep your own package line)
import model.sales.Sale;
import model.sales.SaleItem;
import service.SaleService;
import ui.ConsoleInput;

import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class SalesHistoryMenu {
    private static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

    private final Scanner scanner;
    private final ConsoleInput input;
    private final SaleService ss;

    public SalesHistoryMenu(Scanner scanner, ConsoleInput input, SaleService ss) {
        this.scanner = scanner;
        this.input = input;
        this.ss = ss;
    }

    public void show() {
        List<Sale> sales = ss.getAll();
        if (sales.isEmpty()) {
            System.out.println("No sales yet.");
            return;
        }

        System.out.println("\n===== SALES HISTORY =====");
        System.out.printf("%-6s %-18s %s%n", "ID", "DATE", "TOTAL");
        for (Sale s : sales) {
            System.out.printf("%-6d %-18s %s UZS%n",
                    s.getId(), s.getDate().format(FORMAT), s.getTotal());
        }

        while (true) {
            int id = input.readInt(scanner, "\nSale id for details (0 to go back): ");
            if (id == 0) return;

            Optional<Sale> found = ss.findById(id);
            if (found.isEmpty()) {
                System.out.println("Sale not found.");
                continue;
            }

            Sale sale = found.get();
            System.out.println("\n------- SALE #" + sale.getId() + " -------");
            System.out.println("Date: " + sale.getDate().format(FORMAT));
            for (SaleItem item : sale.getItems()) {
                System.out.printf("%-25s x%-4d %s%n",
                        item.getProduct().getName(), item.getQuantity(), item.getTotal());
            }
            System.out.println("Total: " + sale.getTotal() + " UZS");
        }
    }
}
