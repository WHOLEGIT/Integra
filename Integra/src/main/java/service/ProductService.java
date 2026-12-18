package service;

import model.Category;
import model.Product;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ProductService {
    private List<Product> products = new ArrayList<>();
    private int amountOfProducts = 0;
    private int nextID = 1;

    public void addProduct(String name, BigDecimal costPrice, BigDecimal retailPrice, int amount, Category category) {
        Product product = new Product(name, costPrice, retailPrice, amount, category, nextID++);
        amountOfProducts += amount;
        products.add(product);
    }

    public int getTotalStock() {
        int total = 0;
        for (Product p : products) {
            total += p.getAmount();
        }
        return total;
    }

    public boolean removeProduct(String name) {
        return products.removeIf(p -> p.getName().equalsIgnoreCase(name));
    }

    public List<Product> getAll() {
        return products;
    }

    public Optional<Product> findById(int id) {
        return products.stream()
                .filter(p -> p.getId() == id)
                .findFirst();
    }

    public boolean isEmpty() {
        return products.isEmpty();
    }
}
