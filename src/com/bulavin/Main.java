package com.bulavin;

public class Main {
    public static void main(String[] args) {
        System.out.println("Практическая работа №5 - Система управления автозаправками");
        System.out.println("Автор: Bulavin");
        System.out.println("=".repeat(50));
        System.out.println("Новые функции:");
        System.out.println("- Срок годности товаров");
        System.out.println("- Автоматическое удаление просроченных товаров");
        System.out.println("- Сохранение данных в файлы");
        System.out.println("- Сортировка при сохранении");
        System.out.println("=".repeat(50));

        Menu menu = new Menu();
        menu.showMainMenu();

        System.out.println("Программа завершена. До свидания!");
    }
}