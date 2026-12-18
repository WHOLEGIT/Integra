package model.sales;

import model.Product;

import java.math.BigDecimal;

public class SaleItem {
    private final Product product;
    private final int quantity;
    private final BigDecimal price;

    public SaleItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
        this.price = product.getRetailPrice();
    }

    public BigDecimal getTotal() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }

    public int getQuantity() {
        return quantity;
    }

    public Product getProduct() {
        return product;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
