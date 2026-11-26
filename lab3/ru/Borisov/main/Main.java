package ru.student.main;

import ru.student.people.Name;
import ru.student.people.Person;
import ru.student.secrets.Secret;
import ru.student.geometry.Point;
import ru.student.geometry.Point3D;
import ru.student.birds.Bird;
import ru.student.birds.Sparrow;
import ru.student.birds.Cuckoo;
import ru.student.birds.Parrot;
import ru.student.animals.Meowable;
import ru.student.animals.Cat;
import ru.student.animals.RobotCat;
import java.util.Scanner;
import static java.lang.Integer.parseInt;
import static java.lang.Math.pow;

public class Main {
    private final Scanner input;

    public Main(Scanner input) {
        this.input = input;
    }

    public static void main(String[] args) {
        Main program = new Main(new Scanner(System.in));
        if (args.length >= 2) {
            try {
                System.out.println("Степень из аргументов запуска: " + power(args[0], args[1]));
            } catch (NumberFormatException e) {
                System.out.println("Аргументы запуска должны быть целыми числами");
            }
        }
        program.start();
    }

    public static double power(String x, String y) {
        return pow(parseInt(x), parseInt(y));
    }

    public static void makeMeow(Meowable... animals) {
        for (Meowable animal : animals) {
            animal.meow();
        }
    }

    private void start() {
        while (true) {
            System.out.println("1. Имя и человек (1.7, 1.8)");
            System.out.println("2. Секреты (2.2)");
            System.out.println("3. Трехмерная точка (3.5)");
            System.out.println("4. Птицы (4.3)");
            System.out.println("5. Мяуканье (5.4)");
            System.out.println("6. Сравнение точек (6.2)");
            System.out.println("7. Возведение в степень (7.3)");
            System.out.println("8. Клонирование точки (8.4)");
            System.out.println("0. Выход");
            int choice = readInt("Выберите пункт: ", 0, 8);
            switch (choice) {
                case 1 -> showPeople();
                case 2 -> showSecrets();
                case 3 -> showPoint3D();
                case 4 -> showBirds();
                case 5 -> showMeowing();
                case 6 -> showEquality();
                case 7 -> showPower();
                case 8 -> showClone();
                case 0 -> {
                    return;
                }
            }
        }
    }

    private int readInt(String message, int min, int max) {
        while (true) {
            System.out.print(message);
            try {
                int value = parseInt(input.nextLine().trim());
                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число");
                continue;
            }
            System.out.println("Допустимый диапазон: от " + min + " до " + max);
        }
    }

    private String readText(String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Поле нельзя оставлять пустым");
        }
    }

    private Name readName() {
        while (true) {
            System.out.print("Фамилия (можно пропустить): ");
            String lastName = input.nextLine();
            System.out.print("Имя (можно пропустить): ");
            String firstName = input.nextLine();
            System.out.print("Отчество (можно пропустить): ");
            String middleName = input.nextLine();
            try {
                return new Name(lastName, firstName, middleName);
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void showPeople() {
        System.out.println("\nСоздание человека");
        Name name = readName();
        Person father = null;
        if (readInt("Указать отца? 1 - да, 0 - нет: ", 0, 1) == 1) {
            System.out.println("Данные отца");
            Name fatherName = readName();
            int fatherHeight = readInt("Рост отца (1-500): ", 1, 500);
            father = new Person(fatherName, fatherHeight, null);
        }
        int height = readInt("Рост человека (1-500): ", 1, 500);
        Person person = new Person(name, height, father);
        System.out.println(person);
        System.out.println("Имя объекта: " + person.getName());
        System.out.println("Фамилия: " + name.getLastName());
        System.out.println("Имя: " + name.getFirstName());
        System.out.println("Отчество: " + name.getMiddleName());
        System.out.println("Отец: " + (person.getFather() == null ? "не указан" : person.getFather()));
        System.out.println("Текущий рост: " + person.getHeight());
        int updatedHeight = readInt("Новый рост (1-500): ", 1, 500);
        person.setHeight(updatedHeight);
        System.out.println("После изменения: " + person);
    }

    private void showSecrets() {
        System.out.println("\nСоздание секрета");
        String firstName = readText("Имя первого хранителя: ");
        String message = readText("Текст секрета: ");
        Secret first = new Secret(firstName, message);
        Secret last = first;
        int count = readInt("Сколько раз передать секрет (1-10): ", 1, 10);
        for (int i = 0; i < count; i++) {
            String name = readText("Имя следующего хранителя: ");
            last = new Secret(last, name);
            System.out.println(last + ", номер: " + last.getNumber());
        }
        System.out.println("У первого хранителя после него узнали секрет: " + first.getNextCount());
        System.out.println("Следующий после первого: " + first.getHolder(1));
        System.out.println("Предыдущий для последнего: " + last.getHolder(-1));
        System.out.println("Разница длины секрета: " + first.getTextLengthDifference(1));
        System.out.println("Следующих после последнего: " + last.getNextCount());
    }

    private void showPoint3D() {
        System.out.println("\nТрехмерная точка");
        int x = readInt("X: ", -100000, 100000);
        int y = readInt("Y: ", -100000, 100000);
        int z = readInt("Z: ", -100000, 100000);
        Point3D point = new Point3D(x, y, z);
        System.out.println("Точка: " + point);
        System.out.println("X=" + point.getX() + ", Y=" + point.getY() + ", Z=" + point.getZ());
        point.setX(readInt("Новый X: ", -100000, 100000));
        point.setY(readInt("Новый Y: ", -100000, 100000));
        point.setZ(readInt("Новый Z: ", -100000, 100000));
        System.out.println("После изменения: " + point);
        System.out.println("Копия: " + point.clone());
    }

    private void showBirds() {
        System.out.println("\nПтицы");
        String sparrowName = readText("Имя воробья: ");
        String cuckooName = readText("Имя кукушки: ");
        String parrotName = readText("Имя попугая: ");
        String parrotText = readText("Текст попугая: ");
        Bird[] birds = {
                new Sparrow(sparrowName),
                new Cuckoo(cuckooName),
                new Parrot(parrotName, parrotText)
        };
        for (Bird bird : birds) {
            System.out.println(bird + " (имя: " + bird.getName() + ")");
            bird.sing();
        }
    }

    private void showMeowing() {
        System.out.println("\nМяуканье");
        int count = readInt("Количество котов (1-10): ", 1, 10);
        Meowable[] animals = new Meowable[count + 1];
        for (int i = 0; i < count; i++) {
            Cat cat = new Cat(readText("Имя кота " + (i + 1) + ": "));
            System.out.println(cat + ", имя: " + cat.getName());
            animals[i] = cat;
        }
        RobotCat robot = new RobotCat(readText("Модель робокота: "));
        System.out.println(robot + ", модель: " + robot.getModel());
        animals[count] = robot;
        makeMeow(animals);
    }

    private void showEquality() {
        System.out.println("\nПервая точка");
        Point a = new Point(readInt("X1: ", -100000, 100000),
                readInt("Y1: ", -100000, 100000));
        System.out.println("Вторая точка");
        Point b = new Point(readInt("X2: ", -100000, 100000),
                readInt("Y2: ", -100000, 100000));
        System.out.println("Первая: " + a + ", вторая: " + b);
        System.out.println("Точки одинаковые: " + a.equals(b));
        System.out.println("Хеши: " + a.hashCode() + " и " + b.hashCode());
    }

    private void showPower() {
        System.out.println("\nВозведение в степень");
        int x = readInt("Основание X: ", -100000, 100000);
        int y = readInt("Показатель Y: ", -100, 100);
        System.out.println("Результат: " + power(String.valueOf(x), String.valueOf(y)));
    }

    private void showClone() {
        System.out.println("\nКлонирование точки");
        Point original = new Point(readInt("X: ", -100000, 100000),
                readInt("Y: ", -100000, 100000));
        Point copy = original.clone();
        System.out.println("Оригинал: " + original + ", копия: " + copy);
        System.out.println("Равны по координатам: " + original.equals(copy));
        copy.setX(readInt("Новый X для копии: ", -100000, 100000));
        System.out.println("Оригинал: " + original + ", копия: " + copy);
    }
}
