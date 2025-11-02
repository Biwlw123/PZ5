package com.bulavin;

import java.util.*;
import java.io.*;

public class Menu {
    private final Scanner scanner;
    private final ProductManager productManager;
    private final GasStationManager gasStationManager;
    private final ExpirationChecker expirationChecker;

    public Menu() {
        this.scanner = new Scanner(System.in, "Cp866");
        this.productManager = new ProductManager();
        this.gasStationManager = new GasStationManager(productManager);
        this.expirationChecker = new ExpirationChecker(gasStationManager);
        initializeSampleData();
        expirationChecker.startChecking();
        System.out.println("✅ АВТОМАТИЧЕСКАЯ ПРОВЕРКА СРОКОВ ГОДНОСТИ ЗАПУЩЕНА!");
        System.out.println("   Проверка каждые 2 секунды...");
    }

    private void initializeSampleData() {
        // ТОВАРЫ С ОЧЕНЬ КОРОТКИМИ СРОКАМИ ДЛЯ ТЕСТА
        System.out.println("\n=== СОЗДАНИЕ ТЕСТОВЫХ ДАННЫХ ===");

        Product[] sampleProducts = {
                new Product("Вода", 50, 15),      // 15 секунд
                new Product("Шоколадка", 70, 25), // 25 секунд
                new Product("Чипсы", 90, 35),     // 35 секунд
                new Product("Кофе", 120, 45),     // 45 секунд
                new Product("Бутерброд", 150, 60) // 60 секунд
        };

        for (Product product : sampleProducts) {
            productManager.addProduct(product);
            System.out.println("Создан товар: " + product.getName() + " (срок: " + product.getSecondsUntilExpiration() + " сек.)");
        }

        // АВТОЗАПРАВКИ
        GasStation station1 = new GasStation(
                "АЗС 'Стандарт'",
                new Product("92", 45.0),
                new Product("95", 48.0),
                new Product("98", 52.0),
                new Product("100", 55.0),
                new Product("ДТ", 47.0),
                new Product[]{sampleProducts[0], sampleProducts[1], sampleProducts[2]}
        );

        GasStation station2 = new GasStation(
                "АЗС 'Эко'",
                new Product("92", 46.0),
                new Product("95", 49.0),
                new Product("98", 53.0),
                new Product("100", 56.0),
                new Product("ДТ", 48.0),
                new Product[]{sampleProducts[3], sampleProducts[4]}
        );

        gasStationManager.addGasStation(station1);
        gasStationManager.addGasStation(station2);

        System.out.println("\n✅ Тестовые данные созданы!");
        System.out.println("   Товары будут автоматически удаляться по истечении срока");
        System.out.println("   Следите за сообщениями в консоли...\n");
    }

    public void showMainMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(50));
            System.out.println("    СИСТЕМА УПРАВЛЕНИЯ АВТОЗАПРАВКАМИ");
            System.out.println("        Практическая работа №5");
            System.out.println("          Автор: Bulavin");
            System.out.println("=".repeat(50));
            System.out.println("1. Управление товарами");
            System.out.println("2. Управление автозаправками");
            System.out.println("3. Аналитика");
            System.out.println("4. Сохранение в файл");
            System.out.println("5. Удалить просроченные товары (ручное)");
            System.out.println("6. Показать статус товаров");
            System.out.println("7. Выход");
            System.out.println("-".repeat(50));
            System.out.print("Выберите пункт меню: ");

            int choice = readIntInput();

            switch (choice) {
                case 1 -> showProductMenu();
                case 2 -> showGasStationMenu();
                case 3 -> showAnalyticsMenu();
                case 4 -> showSaveMenu();
                case 5 -> removeExpiredProducts();
                case 6 -> showProductsStatus();
                case 7 -> {
                    System.out.println("Выход из программы...");
                    expirationChecker.stopChecking();
                    return;
                }
                default -> System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    private void showProductMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("        УПРАВЛЕНИЕ ТОВАРАМИ");
            System.out.println("=".repeat(40));
            System.out.println("1. Добавить товар");
            System.out.println("2. Удалить товар");
            System.out.println("3. Показать все товары");
            System.out.println("4. Назад");
            System.out.println("-".repeat(40));
            System.out.print("Выберите пункт меню: ");

            int choice = readIntInput();

            switch (choice) {
                case 1 -> addProduct();
                case 2 -> removeProduct();
                case 3 -> showProducts();
                case 4 -> { return; }
                default -> System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    private void showGasStationMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("    УПРАВЛЕНИЕ АВТОЗАПРАВКАМИ");
            System.out.println("=".repeat(40));
            System.out.println("1. Добавить автозаправку");
            System.out.println("2. Удалить автозаправку");
            System.out.println("3. Показать все автозаправки");
            System.out.println("4. Назад");
            System.out.println("-".repeat(40));
            System.out.print("Выберите пункт меню: ");

            int choice = readIntInput();

            switch (choice) {
                case 1 -> addGasStation();
                case 2 -> removeGasStation();
                case 3 -> showGasStations();
                case 4 -> { return; }
                default -> System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    private void showAnalyticsMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("          АНАЛИТИКА");
            System.out.println("=".repeat(40));
            System.out.println("1. Товары на автозаправках");
            System.out.println("2. Товары не на автозаправках");
            System.out.println("3. Назад");
            System.out.println("-".repeat(40));
            System.out.print("Выберите пункт меню: ");

            int choice = readIntInput();

            switch (choice) {
                case 1 -> gasStationManager.displayProductsOnStations();
                case 2 -> gasStationManager.displayProductsNotOnStations();
                case 3 -> { return; }
                default -> System.out.println("Неверный выбор! Попробуйте снова.");
            }
        }
    }

    private void showSaveMenu() {
        while (true) {
            System.out.println("\n" + "=".repeat(40));
            System.out.println("        СОХРАНЕНИЕ В ФАЙЛ");
            System.out.println("=".repeat(40));
            System.out.println("1. Сохранить товары в файл");
            System.out.println("2. Сохранить автозаправки в файл");
            System.out.println("3. Сохранить все данные");
            System.out.println("4. Назад");
            System.out.println("-".repeat(40));
            System.out.print("Выберите пункт меню: ");

            int choice = readIntInput();

            switch (choice) {
                case 1 -> productManager.saveProductsToFile();
                case 2 -> gasStationManager.saveGasStationsToFile();
                case 3 -> FileManager.saveAllData(productManager, gasStationManager);
                case 4 -> { return; }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    private void addProduct() {
        System.out.print("Введите название товара: ");
        String name = scanner.nextLine();

        System.out.print("Введите цену товара: ");
        double price = readDoubleInput();

        System.out.print("Введите срок годности в секундах (0 для значения по умолчанию 60 сек.): ");
        long expiration = readLongInput();

        if (expiration <= 0) {
            expiration = 60;
        }

        productManager.addProduct(name, price, expiration);
    }

    private void removeProduct() {
        if (productManager.getProductCount() == 0) {
            System.out.println("Список товаров пуст.");
            return;
        }

        System.out.println("1. Удалить по номеру");
        System.out.println("2. Удалить по названию");
        System.out.print("Выберите способ удаления: ");

        int choice = readIntInput();

        if (choice == 1) {
            productManager.displayProducts(1);
            System.out.print("Введите номер товара для удаления: ");
            int index = readIntInput() - 1;

            if (!productManager.removeProduct(index)) {
                System.out.println("Неверный номер товара!");
            }
        } else if (choice == 2) {
            System.out.print("Введите название товара для удаления: ");
            String name = scanner.nextLine();

            if (!productManager.removeProduct(name)) {
                System.out.println("Товар с таким названием не найден!");
            }
        } else {
            System.out.println("Неверный выбор!");
        }
    }

    private void showProducts() {
        System.out.println("\nВарианты сортировки:");
        System.out.println("1. В порядке добавления");
        System.out.println("2. По возрастанию цены");
        System.out.println("3. По убыванию цены");
        System.out.print("Выберите тип сортировки: ");

        int sortType = readIntInput();
        productManager.displayProducts(sortType);
    }

    private void addGasStation() {
        System.out.print("Введите название автозаправки: ");
        String name = scanner.nextLine();

        System.out.println("Введите цены на топливо:");
        System.out.print("92: "); double p92 = readDoubleInput();
        System.out.print("95: "); double p95 = readDoubleInput();
        System.out.print("98: "); double p98 = readDoubleInput();
        System.out.print("100: "); double p100 = readDoubleInput();
        System.out.print("ДТ: "); double diesel = readDoubleInput();

        List<Product> selectedProducts = selectProductsForStation();

        GasStation station = new GasStation(
                name,
                new Product("92", p92),
                new Product("95", p95),
                new Product("98", p98),
                new Product("100", p100),
                new Product("ДТ", diesel),
                selectedProducts.toArray(new Product[0])
        );

        gasStationManager.addGasStation(station);
    }

    private List<Product> selectProductsForStation() {
        List<Product> selected = new ArrayList<>();
        List<Product> allProducts = productManager.getAllProducts();

        if (allProducts.isEmpty()) {
            System.out.println("Нет доступных товаров.");
            return selected;
        }

        System.out.println("\nДоступные товары:");
        for (int i = 0; i < allProducts.size(); i++) {
            System.out.printf("%d. ", i + 1);
            allProducts.get(i).draw();
        }

        System.out.println("Введите номера товаров через пробел (0 для завершения): ");
        String input = scanner.nextLine();
        String[] indices = input.split(" ");

        for (String indexStr : indices) {
            try {
                int index = Integer.parseInt(indexStr) - 1;
                if (index >= 0 && index < allProducts.size()) {
                    selected.add(allProducts.get(index));
                } else if (index == -1) {
                    break;
                }
            } catch (NumberFormatException e) {
                // Пропускаем нечисловые вводы
            }
        }

        return selected;
    }

    private void removeGasStation() {
        if (gasStationManager.getGasStationCount() == 0) {
            System.out.println("Список автозаправок пуст.");
            return;
        }

        System.out.println("1. Удалить по номеру");
        System.out.println("2. Удалить по названию");
        System.out.print("Выберите способ удаления: ");

        int choice = readIntInput();

        if (choice == 1) {
            gasStationManager.displayGasStations(1);
            System.out.print("Введите номер автозаправки для удаления: ");
            int index = readIntInput() - 1;

            if (!gasStationManager.removeGasStation(index)) {
                System.out.println("Неверный номер автозаправки!");
            }
        } else if (choice == 2) {
            System.out.print("Введите название автозаправки для удаления: ");
            String name = scanner.nextLine();

            if (!gasStationManager.removeGasStation(name)) {
                System.out.println("Автозаправка с таким названием не найдена!");
            }
        } else {
            System.out.println("Неверный выбор!");
        }
    }

    private void showGasStations() {
        System.out.println("\nВарианты сортировки:");
        System.out.println("1. В порядке добавления");
        System.out.println("2. По возрастанию средней цены");
        System.out.println("3. По убыванию средней цены");
        System.out.print("Выберите тип сортировки: ");

        int sortType = readIntInput();
        gasStationManager.displayGasStations(sortType);
    }

    private void removeExpiredProducts() {
        gasStationManager.manualRemoveExpiredProducts();
    }

    private void showProductsStatus() {
        System.out.println("\n=== СТАТУС ТОВАРОВ НА АВТОЗАПРАВКАХ ===");
        List<GasStation> stations = gasStationManager.getAllGasStations();

        for (GasStation station : stations) {
            System.out.println("\n" + station.getName() + ":");
            List<Product> products = station.getProductsList();

            if (products.isEmpty()) {
                System.out.println("  Нет товаров");
            } else {
                for (Product product : products) {
                    System.out.print("  - ");
                    product.draw();
                }
            }
        }
    }

    private int readIntInput() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Введите целое число: ");
            }
        }
    }

    private double readDoubleInput() {
        while (true) {
            try {
                return Double.parseDouble(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Введите число: ");
            }
        }
    }

    private long readLongInput() {
        while (true) {
            try {
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.print("Введите целое число: ");
            }
        }
    }
}