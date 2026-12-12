import java.util.List;
import java.util.Objects;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

public class CollectTask {
    private final String name;

    public CollectTask(String name) {
        this.name = name;
    }

    public <T, C> C collect(List<T> source,
                            Supplier<C> collectionFactory,
                            BiConsumer<C, ? super T> addValue) {
        Objects.requireNonNull(source, "Исходный список не должен быть null.");
        Objects.requireNonNull(collectionFactory, "Фабрика коллекции не должна быть null.");
        Objects.requireNonNull(addValue, "Способ добавления значений не должен быть null.");

        C result = Objects.requireNonNull(collectionFactory.get(), "Фабрика вернула null.");
        for (T value : source) {
            addValue.accept(result, value);
        }
        return result;
    }

    @Override
    public String toString() {
        return "Задача «Коллекционирование»{" + name + "}";
    }
}
