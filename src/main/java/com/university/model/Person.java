package com.university.model;

public class Person {
    private long id;
    private String firstName;
    private String lastName;
    private int age;
    private String gender;

    public Person(long id, String firstName, String lastName, int age, String gender) {
        this.id = id;
        setFirstName(firstName);
        setLastName(lastName);
        setAge(age);
        setGender(gender);
    }

    public long getId() { return id; }
    public void setId(long id) {
        if (id < 0) throw new IllegalArgumentException("ID cannot be negative");
        this.id = id;
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) {
        if (firstName == null || firstName.isBlank()) throw new IllegalArgumentException("First name is required");
        this.firstName = firstName.trim();
    }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) {
        if (lastName == null || lastName.isBlank()) throw new IllegalArgumentException("Last name is required");
        this.lastName = lastName.trim();
    }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age < 18) throw new IllegalArgumentException("Person must be at least 18");
        this.age = age;
    }

    public String getGender() { return gender; }
    public void setGender(String gender) {
        if (gender == null || !(gender.equalsIgnoreCase("M") || gender.equalsIgnoreCase("F")))
            throw new IllegalArgumentException("Gender must be M or F");
        this.gender = gender.toUpperCase();
    }

    @Override
    public String toString() {
        return "Person{id=" + id + ", firstName='" + firstName + "', lastName='" +
                lastName + "', age=" + age + ", gender='" + gender + "'}";
    }
}
