package ru.student.birds;

public class Sparrow extends Bird {
    private final String voice;

    public Sparrow(String name) {
        super(name);
        voice = "чырык";
    }

    @Override
    public void sing() {
        System.out.println(voice);
    }

    @Override
    public String toString() {
        return "Воробей " + getName();
    }
}
