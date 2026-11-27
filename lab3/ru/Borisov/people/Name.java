package ru.Borisov.people;

public final class Name {
    private final String lastName;
    private final String firstName;
    private final String middleName;

    public Name(String lastName, String firstName, String middleName) {
        this.lastName = clean(lastName);
        this.firstName = clean(firstName);
        this.middleName = clean(middleName);
        if (this.lastName.isEmpty() && this.firstName.isEmpty() && this.middleName.isEmpty()) {
            throw new IllegalArgumentException("Хотя бы одна часть имени должна быть заполнена");
        }
    }

    private String clean(String value) {
        return value == null ? "" : value.trim();
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    @Override
    public String toString() {
        return (lastName + " " + firstName + " " + middleName).trim().replaceAll(" +", " ");
    }
}
