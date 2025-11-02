package com.bulavin;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class GasStation implements IDrawable, Comparable<GasStation>, Serializable {
    private final String name;
    private final Product petrol92;
    private final Product petrol95;
    private final Product petrol98;
    private final Product petrol100;
    private final Product diesel;
    private List<Product> products; // Теперь это изменяемый список!

    public GasStation() {
        this.name = "Unknown Station";
        this.petrol92 = new Product("92", 0.0);
        this.petrol95 = new Product("95", 0.0);
        this.petrol98 = new Product("98", 0.0);
        this.petrol100 = new Product("100", 0.0);
        this.diesel = new Product("ДТ", 0.0);
        this.products = new ArrayList<>();
    }

    public GasStation(String name, Product petrol92, Product petrol95,
                      Product petrol98, Product petrol100, Product diesel,
                      Product[] products) {
        this.name = name;
        this.petrol92 = petrol92;
        this.petrol95 = petrol95;
        this.petrol98 = petrol98;
        this.petrol100 = petrol100;
        this.diesel = diesel;
        this.products = new ArrayList<>();
        if (products != null) {
            for (Product product : products) {
                this.products.add(product);
            }
        }
    }

    public double cost() {
        double total = petrol92.getPrice() + petrol95.getPrice() +
                petrol98.getPrice() + petrol100.getPrice() +
                diesel.getPrice();
        return total / 5;
    }

    public Product[] getAllProducts() {
        return products.toArray(new Product[0]);
    }

    public List<Product> getProductsList() {
        return new ArrayList<>(products);
    }

    public boolean hasProduct(Product product) {
        return products.contains(product);
    }

    // ДОБАВЛЯЕМ МЕТОД ДЛЯ УДАЛЕНИЯ ПРОСРОЧЕННЫХ ТОВАРОВ
    public int removeExpiredProducts() {
        int removedCount = 0;
        List<Product> toRemove = new ArrayList<>();

        for (Product product : products) {
            if (product.isExpired()) {
                toRemove.add(product);
                removedCount++;
            }
        }

        products.removeAll(toRemove);
        return removedCount;
    }

    // ДОБАВЛЯЕМ МЕТОД ДЛЯ ПОЛУЧЕНИЯ КОЛИЧЕСТВА ПРОСРОЧЕННЫХ ТОВАРОВ
    public int getExpiredProductsCount() {
        int count = 0;
        for (Product product : products) {
            if (product.isExpired()) {
                count++;
            }
        }
        return count;
    }

    // ДОБАВЛЯЕМ МЕТОД ДЛЯ ДОБАВЛЕНИЯ ТОВАРА
    public void addProduct(Product product) {
        products.add(product);
    }

    // ДОБАВЛЯЕМ МЕТОД ДЛЯ УДАЛЕНИЯ ТОВАРА
    public boolean removeProduct(Product product) {
        return products.remove(product);
    }

    @Override
    public String toString() {
        return String.format("GasStation{name='%s', avgPrice=%.1f}", name, cost());
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        GasStation that = (GasStation) obj;
        return name.equals(that.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode();
    }

    @Override
    public void draw() {
        System.out.printf("Автозаправка: %s | 92: %.1f руб. | 95: %.1f руб. | 98: %.1f руб. | 100: %.1f руб. | ДТ: %.1f руб.%n",
                name, petrol92.getPrice(), petrol95.getPrice(),
                petrol98.getPrice(), petrol100.getPrice(), diesel.getPrice());

        int expiredCount = getExpiredProductsCount();
        if (expiredCount > 0) {
            System.out.printf("  ⚠️  Просроченных товаров: %d%n", expiredCount);
        }

        if (!products.isEmpty()) {
            System.out.println("  Товары:");
            for (Product product : products) {
                System.out.print("    - ");
                product.draw();
            }
        }
    }

    @Override
    public int compareTo(GasStation other) {
        return Double.compare(this.cost(), other.cost());
    }

    public String getName() { return name; }
    public Product getPetrol92() { return petrol92; }
    public Product getPetrol95() { return petrol95; }
    public Product getPetrol98() { return petrol98; }
    public Product getPetrol100() { return petrol100; }
    public Product getDiesel() { return diesel; }
}