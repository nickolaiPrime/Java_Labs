package ru.Borisov.lab4.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Predicate;

public class FilterTask {
    private final String name;

    public FilterTask(String name) {
        this.name = name;
    }

    public <T> List<T> filter(List<T> source, Predicate<? super T> condition) {
        Objects.requireNonNull(source, "Исходный список не должен быть null.");
        Objects.requireNonNull(condition, "Условие не должно быть null.");

        List<T> result = new ArrayList<>();
        for (T value : source) {
            if (condition.test(value)) {
                result.add(value);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "Задача «Фильтр»{" + name + "}";
    }
}
