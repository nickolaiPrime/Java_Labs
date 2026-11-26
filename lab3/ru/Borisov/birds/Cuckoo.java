package ru.student.birds;

import java.util.Random;

public class Cuckoo extends Bird {
    private final int maxCalls;

    public Cuckoo(String name) {
        super(name);
        maxCalls = 10;
    }

    @Override
    public void sing() {
        int count = new Random().nextInt(maxCalls) + 1;
        for (int i = 0; i < count; i++) {
            System.out.println("ку-ку");
        }
    }

    @Override
    public String toString() {
        return "Кукушка " + getName();
    }
}
