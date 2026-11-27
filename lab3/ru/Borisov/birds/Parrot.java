package ru.Borisov.birds;

import java.util.Random;

public class Parrot extends Bird {
    private final String text;

    public Parrot(String name, String text) {
        super(name);
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Попугаю нужен текст");
        }
        this.text = text;
    }

    @Override
    public void sing() {
        int count = new Random().nextInt(text.length()) + 1;
        System.out.println(text.substring(0, count));
    }

    @Override
    public String toString() {
        return "Попугай " + getName() + ", текст: " + text;
    }
}
