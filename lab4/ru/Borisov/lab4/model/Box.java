package ru.Borisov.lab4.model;

public class Box<T> {
    private T value;
    private boolean occupied;

    public Box() {
        this.value = null;
        this.occupied = false;
    }

    public Box(T value) {
        this.value = value;
        this.occupied = true;
    }

    public void put(T value) {
        if (occupied) {
            throw new IllegalStateException("Коробка уже заполнена.");
        }
        this.value = value;
        this.occupied = true;
    }

    public T get() {
        if (!occupied) {
            throw new IllegalStateException("Коробка пуста.");
        }
        return value;
    }

    public T take() {
        T result = get();
        value = null;
        occupied = false;
        return result;
    }

    public boolean isFull() {
        return occupied;
    }

    public boolean isEmpty() {
        return !occupied;
    }

    @Override
    public String toString() {
        return occupied ? "Коробка{значение=" + value + "}" : "Коробка{пустая}";
    }
}
