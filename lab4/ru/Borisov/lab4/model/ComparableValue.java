package ru.Borisov.lab4.model;

import ru.Borisov.lab4.interfaces.ComparableEntity;

public class ComparableValue implements ComparableEntity<ComparableValue> {
    private final double value;

    public ComparableValue(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    @Override
    public int compare(ComparableValue other) {
        if (other == null) {
            throw new IllegalArgumentException("Нельзя сравнить значение с null.");
        }
        if (value > other.value) {
            return 1;
        }
        if (value < other.value) {
            return -1;
        }
        return 0;
    }

    @Override
    public String toString() {
        return "Сравнимое значение{" + value + "}";
    }
}
