package com.bulavin;

import java.util.*;
import java.io.*;

public class GasStationManager {
    private final List<GasStation> gasStations;
    private final ProductManager productManager;

    public GasStationManager(ProductManager productManager) {
        this.gasStations = new ArrayList<>();
        this.productManager = productManager;
    }

    public void addGasStation(GasStation station) {
        gasStations.add(station);
        System.out.println("Автозаправка добавлена: " + station.getName());
    }

    public boolean removeGasStation(int index) {
        if (index >= 0 && index < gasStations.size()) {
            GasStation removed = gasStations.remove(index);
            System.out.println("Автозаправка удалена: " + removed.getName());
            return true;
        }
        return false;
    }

    public boolean removeGasStation(String name) {
        Iterator<GasStation> iterator = gasStations.iterator();
        while (iterator.hasNext()) {
            GasStation station = iterator.next();
            if (station.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                System.out.println("Автозаправка удалена: " + station.getName());
                return true;
            }
        }
        return false;
    }

    public List<GasStation> getAllGasStations() {
        // Автоматически удаляем просроченные товары перед возвратом списка
        removeAllExpiredProducts();
        return new ArrayList<>(gasStations);
    }

    // ГЛАВНЫЙ МЕТОД ДЛЯ УДАЛЕНИЯ ПРОСРОЧЕННЫХ ТОВАРОВ
    public int removeAllExpiredProducts() {
        int totalRemoved = 0;

        for (GasStation station : gasStations) {
            int removedFromStation = station.removeExpiredProducts();
            if (removedFromStation > 0) {
                System.out.println("С заправки '" + station.getName() + "' удалено: " + removedFromStation + " просроченных товаров");
                totalRemoved += removedFromStation;
            }
        }

        return totalRemoved;
    }

    // Ручное удаление просроченных товаров
    public int manualRemoveExpiredProducts() {
        System.out.println("\n=== РУЧНОЕ УДАЛЕНИЕ ПРОСРОЧЕННЫХ ТОВАРОВ ===");
        int totalRemoved = removeAllExpiredProducts();

        if (totalRemoved == 0) {
            System.out.println("Просроченных товаров не найдено");
        } else {
            System.out.println("Всего удалено: " + totalRemoved + " просроченных товаров");
        }

        return totalRemoved;
    }

    public void displayGasStations(int sortType) {
        // Автоматически удаляем просроченные перед выводом
        removeAllExpiredProducts();

        List<GasStation> sortedStations = sortGasStations(gasStations, sortType);

        if (sortedStations.isEmpty()) {
            System.out.println("Список автозаправок пуст.");
            return;
        }

        System.out.println("\n=== СПИСОК АВТОЗАПРАВОК ===");
        for (int i = 0; i < sortedStations.size(); i++) {
            System.out.printf("%d. ", i + 1);
            sortedStations.get(i).draw();
        }
    }

    public void saveGasStationsToFile() {
        // Автоматически удаляем просроченные перед сохранением
        removeAllExpiredProducts();

        System.out.print("Введите имя файла для сохранения автозаправок: ");
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            String filename = reader.readLine();

            System.out.println("\nВарианты сортировки:");
            System.out.println("1. В порядке добавления");
            System.out.println("2. По возрастанию средней цены");
            System.out.println("3. По убыванию средней цены");
            System.out.print("Выберите тип сортировки: ");
            int sortType = Integer.parseInt(reader.readLine());

            int option = FileManager.askFileOverwriteOption(filename);
            switch (option) {
                case 1:
                    if (FileManager.saveGasStationsToFile(gasStations, filename, sortType)) {
                        System.out.println("Автозаправки успешно сохранены в файл: " + filename);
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

    public void displayProductsOnStations() {
        // Автоматически удаляем просроченные перед выводом
        removeAllExpiredProducts();

        Set<Product> productsOnStations = new HashSet<>();

        for (GasStation station : gasStations) {
            for (Product product : station.getProductsList()) {
                // Теперь здесь только не просроченные товары
                productsOnStations.add(product);
            }
        }

        if (productsOnStations.isEmpty()) {
            System.out.println("Нет товаров на автозаправках.");
            return;
        }

        System.out.println("\n=== ТОВАРЫ НА АВТОЗАПРАВКАХ ===");
        List<Product> sortedProducts = new ArrayList<>(productsOnStations);
        sortedProducts.sort(Comparator.naturalOrder());

        for (int i = 0; i < sortedProducts.size(); i++) {
            System.out.printf("%d. ", i + 1);
            sortedProducts.get(i).draw();
        }
    }

    public void displayProductsNotOnStations() {
        // Автоматически удаляем просроченные перед выводом
        removeAllExpiredProducts();

        List<Product> allProducts = productManager.getAllProducts();
        Set<Product> productsOnStations = new HashSet<>();

        for (GasStation station : gasStations) {
            productsOnStations.addAll(station.getProductsList());
        }

        List<Product> productsNotOnStations = new ArrayList<>();
        for (Product product : allProducts) {
            if (!productsOnStations.contains(product)) {
                productsNotOnStations.add(product);
            }
        }

        if (productsNotOnStations.isEmpty()) {
            System.out.println("Все товары есть на автозаправках.");
            return;
        }

        System.out.println("\n=== ТОВАРЫ НЕ НА АВТОЗАПРАВКАХ ===");
        productsNotOnStations.sort(Comparator.naturalOrder());

        for (int i = 0; i < productsNotOnStations.size(); i++) {
            System.out.printf("%d. ", i + 1);
            productsNotOnStations.get(i).draw();
        }
    }

    private List<GasStation> sortGasStations(List<GasStation> stations, int sortType) {
        List<GasStation> sorted = new ArrayList<>(stations);
        switch (sortType) {
            case 1: break;
            case 2: sorted.sort(Comparator.naturalOrder()); break;
            case 3: sorted.sort(Comparator.reverseOrder()); break;
        }
        return sorted;
    }

    public int getGasStationCount() {
        return gasStations.size();
    }
}