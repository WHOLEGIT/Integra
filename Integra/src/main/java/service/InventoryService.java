package service;

import model.Category;
import model.Product;
import ui.inventory.InventoryMenu;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class InventoryService {

    ProductService productService;

    public InventoryService(ProductService ps) {
        this.productService = ps;
    }

    public List<Product> getLowStockProducts(int threshold) {
        List<Product> lowStockProducts = new ArrayList<>();

        for (Product product : productService.getAll()) {
            if (product.getAmount() <= threshold) {
                lowStockProducts.add(product);
            }
        }
        return lowStockProducts;
    }

    public List<Product> getOutOfStockProducts() {
        List<Product> outOfStockProducts = new ArrayList<>();

        for (Product product : productService.getAll()) {
            if (product.getAmount() == 0) {
                outOfStockProducts.add(product);
            }
        }
        return outOfStockProducts;
    }

    public BigDecimal costValueOfInventory() {
        BigDecimal cost = BigDecimal.ZERO;

        for (Product p : productService.getAll()) {
            BigDecimal ItemCost = p.getCostPrice().multiply(BigDecimal.valueOf(p.getAmount()));
            cost = cost.add(ItemCost);
        }
        return cost;
    }

    public BigDecimal retailValueOfInventory() {
        BigDecimal cost = BigDecimal.ZERO;

        for (Product p : productService.getAll()) {
            BigDecimal ItemCost = p.getRetailPrice().multiply(BigDecimal.valueOf(p.getAmount()));
            cost = cost.add(ItemCost);
        }
        return cost;
    }
}
