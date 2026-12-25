package ru.Borisov.lab4.tasks;

import java.util.List;
import java.util.Objects;
import java.util.function.BinaryOperator;

public class ReduceTask {
    private final String name;

    public ReduceTask(String name) {
        this.name = name;
    }

    public <T> T reduce(List<T> source, T identity, BinaryOperator<T> operation) {
        Objects.requireNonNull(source, "Исходный список не должен быть null.");
        Objects.requireNonNull(identity, "Начальное значение не должно быть null.");
        Objects.requireNonNull(operation, "Операция не должна быть null.");

        T result = identity;
        for (T value : source) {
            result = operation.apply(result, value);
            if (result == null) {
                throw new IllegalStateException("Операция сокращения вернула null.");
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "Задача «Сокращение»{" + name + "}";
    }
}
