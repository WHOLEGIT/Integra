package service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import model.Category;

public class CategoryService {
    private List<Category> categories = new ArrayList<>();

    public CategoryService() {
        categories.add(new Category(1, "Jeans"));
        categories.add(new Category(2, "T-shirts"));
        categories.add(new Category(3, "Jackets"));
    }

    public List<Category> getAllCategories() {
        return categories;
    }

    public Optional<Category> findByName(String name) {
        return categories.stream()
                .filter(c -> c.getName().equalsIgnoreCase(name))
                .findFirst();
    }
}
