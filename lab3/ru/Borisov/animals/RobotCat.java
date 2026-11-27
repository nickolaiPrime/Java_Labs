package ru.Borisov.animals;

public class RobotCat implements Meowable {
    private final String model;

    public RobotCat(String model) {
        if (model == null || model.trim().isEmpty()) {
            throw new IllegalArgumentException("Нужна модель робокота");
        }
        this.model = model.trim();
    }

    public String getModel() {
        return model;
    }

    @Override
    public void meow() {
        System.out.println(model + ": электронное мяу");
    }

    @Override
    public String toString() {
        return "Робокот " + model;
    }
}
