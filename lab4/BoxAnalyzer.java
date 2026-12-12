import java.util.List;

public class BoxAnalyzer {
    private final String name;

    public BoxAnalyzer(String name) {
        this.name = name;
    }

    public double findMaximum(List<? extends Box<? extends Number>> boxes) {
        if (boxes == null || boxes.isEmpty()) {
            throw new IllegalArgumentException("Набор коробок не должен быть пустым.");
        }

        double maximum = -Double.MAX_VALUE;
        for (Box<? extends Number> box : boxes) {
            if (box == null || box.isEmpty()) {
                throw new IllegalArgumentException("Все коробки должны содержать числа.");
            }
            Number number = box.get();
            if (number == null) {
                throw new IllegalArgumentException("В коробке не должно быть null вместо числа.");
            }
            maximum = Math.max(maximum, number.doubleValue());
        }
        return maximum;
    }

    @Override
    public String toString() {
        return "Анализатор коробок{" + name + "}";
    }
}
