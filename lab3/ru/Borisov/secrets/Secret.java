package ru.Borisov.secrets;

import java.util.Random;

public class Secret {
    private final String holder;
    private final String text;
    private final Secret previous;
    private Secret next;
    private final int number;

    public Secret(String holder, String text) {
        if (holder == null || holder.trim().isEmpty() || text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя хранителя и текст не должны быть пустыми");
        }
        this.holder = holder.trim();
        this.text = text;
        this.previous = null;
        this.number = 1;
    }

    public Secret(Secret source, String holder) {
        if (source == null || holder == null || holder.trim().isEmpty()) {
            throw new IllegalArgumentException("Нужен предыдущий секрет и имя хранителя");
        }
        if (source.next != null) {
            throw new IllegalStateException("Этот секрет уже рассказали другому человеку");
        }
        System.out.println(source.holder + " сказал что " + source.text);
        this.holder = holder.trim();
        this.text = changeText(source.text);
        this.previous = source;
        this.number = source.number + 1;
        source.next = this;
    }

    private String changeText(String original) {
        Random random = new Random();
        int count = random.nextInt(original.length() / 10 + 1);
        StringBuilder value = new StringBuilder(original);
        for (int i = 0; i < count; i++) {
            int position = random.nextInt(value.length() + 1);
            char letter = (char) ('а' + random.nextInt(32));
            value.insert(position, letter);
        }
        return value.toString();
    }

    public int getNumber() {
        return number;
    }

    public int getNextCount() {
        int count = 0;
        Secret current = next;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    private Secret relative(int position) {
        Secret current = this;
        int steps = Math.abs(position);
        for (int i = 0; i < steps; i++) {
            current = position > 0 ? current.next : current.previous;
            if (current == null) {
                throw new IllegalArgumentException("Такого хранителя нет");
            }
        }
        return current;
    }

    public String getHolder(int position) {
        return relative(position).holder;
    }

    public int getTextLengthDifference(int position) {
        return Math.abs(text.length() - relative(position).text.length());
    }

    @Override
    public String toString() {
        return holder + ": это секрет!";
    }
}
