package com.bulavin;

import java.util.Timer;
import java.util.TimerTask;

public class ExpirationChecker {
    private final GasStationManager gasStationManager;
    private Timer timer;

    public ExpirationChecker(GasStationManager gasStationManager) {
        this.gasStationManager = gasStationManager;
    }

    public void startChecking() {
        timer = new Timer(true);
        // Проверяем каждые 2 секунды для быстрой демонстрации
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                checkAndRemoveExpired();
            }
        }, 0, 2000);
    }

    public void stopChecking() {
        if (timer != null) {
            timer.cancel();
        }
    }

    private void checkAndRemoveExpired() {
        int totalRemoved = gasStationManager.removeAllExpiredProducts();
        if (totalRemoved > 0) {
            System.out.println("[" + java.time.LocalTime.now() + "] АВТОМАТИЧЕСКИ УДАЛЕНО: " + totalRemoved + " просроченных товаров");
        }
    }
}