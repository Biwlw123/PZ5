package com.bulavin;

import java.util.*;
import java.io.*;

public class ProductManager {
    private final List<Product> products;

    public ProductManager() {
        this.products = new ArrayList<>();
    }

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Товар добавлен: " + product.getName());
    }

    public void addProduct(String name, double price, long expirationSeconds) {
        Product product = new Product(name, price, expirationSeconds);
        addProduct(product);
    }

    public boolean removeProduct(int index) {
        if (index >= 0 && index < products.size()) {
            Product removed = products.remove(index);
            System.out.println("Товар удален: " + removed.getName());
            return true;
        }
        return false;
    }

    public boolean removeProduct(String name) {
        Iterator<Product> iterator = products.iterator();
        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                System.out.println("Товар удален: " + product.getName());
                return true;
            }
        }
        return false;
    }

    public List<Product> getAllProducts() {
        // Автоматически удаляем просроченные товары
        removeExpiredProducts();
        return new ArrayList<>(products);
    }

    // Метод для удаления просроченных товаров
    private void removeExpiredProducts() {
        Iterator<Product> iterator = products.iterator();
        int removedCount = 0;

        while (iterator.hasNext()) {
            Product product = iterator.next();
            if (product.isExpired()) {
                iterator.remove();
                removedCount++;
            }
        }

        if (removedCount > 0) {
            System.out.println("Автоматически удалено " + removedCount + " просроченных товаров из общего списка");
        }
    }

    public void displayProducts(int sortType) {
        // Автоматически удаляем просроченные перед выводом
        removeExpiredProducts();

        List<Product> sortedProducts = sortProducts(products, sortType);

        if (sortedProducts.isEmpty()) {
            System.out.println("Список товаров пуст.");
            return;
        }

        System.out.println("\n=== СПИСОК ТОВАРОВ ===");
        for (int i = 0; i < sortedProducts.size(); i++) {
            System.out.printf("%d. ", i + 1);
            sortedProducts.get(i).draw();
        }
    }

    public void saveProductsToFile() {
        // Автоматически удаляем просроченные перед сохранением
        removeExpiredProducts();

        System.out.print("Введите имя файла для сохранения товаров: ");
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String filename = reader.readLine();

            System.out.println("\nВарианты сортировки:");
            System.out.println("1. В порядке добавления");
            System.out.println("2. По возрастанию цены");
            System.out.println("3. По убыванию цены");
            System.out.print("Выберите тип сортировки: ");
            int sortType = Integer.parseInt(reader.readLine());

            int option = FileManager.askFileOverwriteOption(filename);
            switch (option) {
                case 1:
                    if (FileManager.saveProductsToFile(products, filename, sortType)) {
                        System.out.println("Товары успешно сохранены в файл: " + filename);
                    }
                    break;
                case 2:
                    System.out.println("Функция дописывания временно недоступна");
                    break;
                case 3:
                    System.out.println("Запись отменена");
                    break;
            }
        } catch (Exception e) {
            System.out.println("Ошибка при сохранении: " + e.getMessage());
        }
    }

    private List<Product> sortProducts(List<Product> products, int sortType) {
        List<Product> sorted = new ArrayList<>(products);
        switch (sortType) {
            case 1: break;
            case 2: sorted.sort(Comparator.naturalOrder()); break;
            case 3: sorted.sort(Comparator.reverseOrder()); break;
        }
        return sorted;
    }

    public Product findProduct(String name) {
        // Автоматически удаляем просроченные перед поиском
        removeExpiredProducts();

        for (Product product : products) {
            if (product.getName().equalsIgnoreCase(name)) {
                return product;
            }
        }
        return null;
    }

    public int getProductCount() {
        return products.size();
    }
}