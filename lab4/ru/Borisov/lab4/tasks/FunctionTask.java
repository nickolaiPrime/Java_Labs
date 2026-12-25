package ru.Borisov.lab4.tasks;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Function;

public class FunctionTask {
    private final String name;

    public FunctionTask(String name) {
        this.name = name;
    }

    public <T, P> List<P> applyToAll(List<T> source, Function<? super T, ? extends P> function) {
        Objects.requireNonNull(source, "Исходный список не должен быть null.");
        Objects.requireNonNull(function, "Функция не должна быть null.");

        List<P> result = new ArrayList<>();
        for (T value : source) {
            result.add(function.apply(value));
        }
        return result;
    }

    @Override
    public String toString() {
        return "Задача «Функция»{" + name + "}";
    }
}
