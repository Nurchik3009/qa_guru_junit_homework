package org.example.data;

public enum Language {
    RU("Сервисы Kaspi.kz"),
    KZ("Kaspi.kz өнімдері");

    public final String description;

    Language(String description) {
        this.description = description;
    }
}
