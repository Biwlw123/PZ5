package com.bulavin;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Product implements IDrawable, Comparable<Product>, Serializable {
    private final String name;
    private final double price;
    private final LocalDateTime expirationDate;
    private final LocalDateTime creationDate;

    public Product() {
        this.name = "Unknown";
        this.price = 0.0;
        this.creationDate = LocalDateTime.now();
        this.expirationDate = creationDate.plusSeconds(60);
    }

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
        this.creationDate = LocalDateTime.now();
        this.expirationDate = creationDate.plusSeconds(60);
    }

    public Product(String name, double price, long expirationSeconds) {
        this.name = name;
        this.price = price;
        this.creationDate = LocalDateTime.now();
        this.expirationDate = creationDate.plusSeconds(expirationSeconds);
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
    public LocalDateTime getExpirationDate() { return expirationDate; }
    public LocalDateTime getCreationDate() { return creationDate; }

    public boolean isExpired() {
        return LocalDateTime.now().isAfter(expirationDate);
    }

    public long getSecondsUntilExpiration() {
        return java.time.Duration.between(LocalDateTime.now(), expirationDate).getSeconds();
    }

    @Override
    public String toString() {
        return String.format("Product{name='%s', price=%.1f, expires=%s}", name, price, expirationDate);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Product product = (Product) obj;
        return Double.compare(product.price, price) == 0 && name.equals(product.name);
    }

    @Override
    public int hashCode() {
        return name.hashCode() + Double.hashCode(price);
    }

    @Override
    public void draw() {
        long secondsLeft = getSecondsUntilExpiration();
        if (secondsLeft > 0) {
            System.out.printf("Товар: %s, цена: %.1f руб., срок годности: %d сек.%n", name, price, secondsLeft);
        } else {
            System.out.printf("Товар: %s, цена: %.1f руб., ПРОСРОЧЕН%n", name, price);
        }
    }

    @Override
    public int compareTo(Product other) {
        return Double.compare(this.price, other.price);
    }
}