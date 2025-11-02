package com.bulavin;

import java.io.*;
import java.util.List;

public class FileManager {

    // Сохранение продуктов в файл (только не просроченные)
    public static boolean saveProductsToFile(List<Product> products, String filename, int sortType) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, false))) {
            // Фильтруем только не просроченные товары
            List<Product> validProducts = new java.util.ArrayList<>();
            for (Product product : products) {
                if (!product.isExpired()) {
                    validProducts.add(product);
                }
            }

            List<Product> sortedProducts = sortProducts(validProducts, sortType);

            writer.println("=== СПИСОК ТОВАРОВ (АКТУАЛЬНЫЕ) ===");
            writer.println("Всего товаров: " + sortedProducts.size());
            writer.println();

            for (int i = 0; i < sortedProducts.size(); i++) {
                Product product = sortedProducts.get(i);
                writer.printf("%d. Товар: %s%n", i + 1, product.getName());
                writer.printf("   Цена: %.1f руб.%n", product.getPrice());
                writer.printf("   Срок годности: %s%n", product.getExpirationDate());
                writer.printf("   Осталось секунд: %d%n", product.getSecondsUntilExpiration());
                writer.println();
            }

            return true;
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении товаров в файл: " + e.getMessage());
            return false;
        }
    }

    // Сохранение автозаправок в файл (только актуальные товары)
    public static boolean saveGasStationsToFile(List<GasStation> stations, String filename, int sortType) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename, false))) {
            List<GasStation> sortedStations = sortGasStations(stations, sortType);

            writer.println("=== СПИСОК АВТОЗАПРАВОК (АКТУАЛЬНЫЕ ТОВАРЫ) ===");
            writer.println("Всего автозаправок: " + sortedStations.size());
            writer.println();

            for (int i = 0; i < sortedStations.size(); i++) {
                GasStation station = sortedStations.get(i);
                writer.printf("%d. Автозаправка: %s%n", i + 1, station.getName());
                writer.printf("   Средняя цена топлива: %.2f руб.%n", station.cost());
                writer.printf("   92: %.1f руб. | 95: %.1f руб. | 98: %.1f руб. | 100: %.1f руб. | ДТ: %.1f руб.%n",
                        station.getPetrol92().getPrice(), station.getPetrol95().getPrice(),
                        station.getPetrol98().getPrice(), station.getPetrol100().getPrice(),
                        station.getDiesel().getPrice());

                // Получаем только не просроченные товары
                List<Product> validProducts = new java.util.ArrayList<>();
                for (Product product : station.getProductsList()) {
                    if (!product.isExpired()) {
                        validProducts.add(product);
                    }
                }

                writer.printf("   Товары (%d шт.):", validProducts.size());
                if (validProducts.size() > 0) {
                    writer.println();
                    for (Product product : validProducts) {
                        writer.printf("     - %s (%.1f руб.)", product.getName(), product.getPrice());
                        writer.printf(" (осталось %d сек.)", product.getSecondsUntilExpiration());
                        writer.println();
                    }
                } else {
                    writer.println(" нет товаров");
                }
                writer.println();
            }

            return true;
        } catch (IOException e) {
            System.out.println("Ошибка при сохранении автозаправок в файл: " + e.getMessage());
            return false;
        }
    }

    // Остальные методы FileManager без изменений...
    public static boolean saveAllData(ProductManager productManager, GasStationManager gasStationManager) {
        try {
            new File("data").mkdirs();
            saveProductsToFile(productManager.getAllProducts(), "data/products.txt", 1);
            saveGasStationsToFile(gasStationManager.getAllGasStations(), "data/gas_stations.txt", 1);
            System.out.println("Данные сохранены в папку data/");
            return true;
        } catch (Exception e) {
            System.out.println("Ошибка при сохранении данных: " + e.getMessage());
            return false;
        }
    }

    public static int askFileOverwriteOption(String filename) {
        File file = new File(filename);
        if (!file.exists()) {
            return 1;
        }

        System.out.println("\nФайл " + filename + " уже существует.");
        System.out.println("1. Заменить содержимое файла");
        System.out.println("2. Дописать в конец файла");
        System.out.println("3. Отказаться от записи");
        System.out.print("Выберите действие: ");

        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
            return Integer.parseInt(reader.readLine());
        } catch (Exception e) {
            return 1;
        }
    }

    private static List<Product> sortProducts(List<Product> products, int sortType) {
        List<Product> sorted = new java.util.ArrayList<>(products);
        switch (sortType) {
            case 1: break;
            case 2: sorted.sort(java.util.Comparator.naturalOrder()); break;
            case 3: sorted.sort(java.util.Comparator.reverseOrder()); break;
        }
        return sorted;
    }

    private static List<GasStation> sortGasStations(List<GasStation> stations, int sortType) {
        List<GasStation> sorted = new java.util.ArrayList<>(stations);
        switch (sortType) {
            case 1: break;
            case 2: sorted.sort(java.util.Comparator.naturalOrder()); break;
            case 3: sorted.sort(java.util.Comparator.reverseOrder()); break;
        }
        return sorted;
    }
}