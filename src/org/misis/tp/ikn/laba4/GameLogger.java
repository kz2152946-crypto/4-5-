package org.misis.tp.ikn.laba4;

import java.util.Objects;

// Одиночка
public class GameLogger {

    // единственный экземпляр класса
    private static GameLogger instance;

    // конструктор приватный - самостоятельно создать экземпляр класса нельзя
    private GameLogger() {}

    // метод для получения одиночки
    public static GameLogger getInstance() {
        if (Objects.isNull(instance)) {
            instance = new GameLogger();
        }

        return instance;
    }

    // поведение одиночки
    public void log(String message) {
        System.out.println("[GAME LOG]: " + message);
    }

}
