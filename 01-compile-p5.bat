@echo off
chcp 65001 >nul
title Practical Work 5 - WORKING VERSION

echo ===============================================
echo    Практическая работа №5 - РАБОЧАЯ ВЕРСИЯ
echo    Автоматическое удаление товаров
echo    Автор: Bulavin
echo ===============================================
echo.

echo Компилируем исправленные файлы...
javac -d out -encoding UTF-8 src\com\bulavin\*.java

if %errorlevel% equ 0 (
    echo ✓ Компиляция успешна!
    echo.
    echo ЗАПУСК ПРОГРАММЫ...
    echo ===============================================
    echo Товары созданы со сроками 15-60 секунд
    echo Автоматическая проверка каждые 2 секунды
    echo Следите за сообщениями об удалении!
    echo ===============================================
    java -Dfile.encoding=UTF-8 -cp out com.bulavin.Main
) else (
    echo ✗ Ошибка компиляции!
)

echo.
pause