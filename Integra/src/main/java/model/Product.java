package model;

import java.math.BigDecimal;

public class Product {
    private int id;
    private String name;
    private BigDecimal costPrice;
    private BigDecimal retailPrice;
    private int amount;
    private final Category category;

    public Product(String name, BigDecimal costPrice, BigDecimal retailPrice, int amount, Category category, int id) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name can't be empty");
        }
        if (costPrice == null || retailPrice == null) {
            throw new IllegalArgumentException("Price can't be null");
        }
        if (costPrice.compareTo(BigDecimal.ZERO) < 0 || retailPrice.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("Price can't be negative");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount can't be negative");
        }

        this.name = name;
        this.costPrice = costPrice;
        this.retailPrice = retailPrice;
        this.amount = amount;
        this.category = category;
        this.id = id;
    }

    public void increaseAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        this.amount += amount;
    }

    public void decreaseAmount(int amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > this.amount) {
            throw new IllegalArgumentException("Not enough stock");
        }
        this.amount -= amount;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getCostPrice() {
        return costPrice;
    }

    public BigDecimal getRetailPrice() {
        return retailPrice;
    }

    public int getAmount() {
        return amount;
    }

    public Category getCategory() {
        return category;
    }

    public int getId() {
        return id;
    }
}
