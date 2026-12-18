package model.sales;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Sale {
    private final int id;
    private final LocalDateTime date = LocalDateTime.now();
    private final List<SaleItem> items;

    public Sale(int id, List<SaleItem> items) {
        this.id = id;
        this.items = new ArrayList<>(items);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (SaleItem item : items) {
            total = total.add(item.getTotal());
        }
        return total;
    }

    public int getId() {
        return id;
    }

    public LocalDateTime getDate() {
        return date;
    }

    public List<SaleItem> getItems() {
        return items;
    }
}
