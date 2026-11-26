package ru.student.birds;

public abstract class Bird {
    private final String name;

    public Bird(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя птицы обязательно");
        }
        this.name = name.trim();
    }

    public String getName() {
        return name;
    }

    public abstract void sing();

    @Override
    public String toString() {
        return "Птица: " + name;
    }
}
