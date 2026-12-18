package service;

import model.sales.Sale;
import model.sales.SaleItem;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class SaleService {
    private final List<Sale> sales = new ArrayList<>();
    private int nextId = 1;

    public Sale completeSale(List<SaleItem> items) {
        for (SaleItem item : items) {
            item.getProduct().decreaseAmount(item.getQuantity());
        }
        Sale sale = new Sale(nextId++, items);
        sales.add(sale);
        return sale;
    }

    public List<Sale> getAll() {
        return sales;
    }

    public Optional<Sale> findById(int id) {
        for (Sale s : sales) {
            if (s.getId() == id) {
                return Optional.of(s);
            }
        }
        return Optional.empty();
    }
}
