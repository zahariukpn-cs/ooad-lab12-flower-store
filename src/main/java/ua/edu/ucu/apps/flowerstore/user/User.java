package ua.edu.ucu.apps.flowerstore.user;

import java.util.List;

/**
 * A "bloated" class: four constructors, and every new field adds more.
 * TODO: replace the constructors with the Builder below and make User immutable
 * (no setters, no public constructors). UserBuilderTest shows the exact API.
 */
public class User {
    private String name;
    private int age;
    private Gender gender;
    private double weight;
    private double height;

    public User(String name, int age, Gender gender, double weight, double height) {
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.weight = weight;
        this.height = height;
    }

    public User(String name, int age, Gender gender) {
        this(name, age, gender, 0, 0);
    }

    public User(String name, Gender gender) {
        this(name, 0, gender, 0, 0);
    }

    public User(String name) {
        this(name, 0, null, 0, 0);
    }

    public static Builder builder() {
        return new Builder();
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Gender getGender() {
        return gender;
    }

    public double getWeight() {
        return weight;
    }

    public double getHeight() {
        return height;
    }

    public List<String> getOccupations() {
        throw new UnsupportedOperationException("TODO");
    }

    public static final class Builder {

        public Builder name(String name) {
            throw new UnsupportedOperationException("TODO");
        }

        public Builder age(int age) {
            throw new UnsupportedOperationException("TODO");
        }

        public Builder gender(Gender gender) {
            throw new UnsupportedOperationException("TODO");
        }

        public Builder weight(double weight) {
            throw new UnsupportedOperationException("TODO");
        }

        public Builder height(double height) {
            throw new UnsupportedOperationException("TODO");
        }

        /** Adds one occupation (like Lombok's @Singular). */
        public Builder occupation(String occupation) {
            throw new UnsupportedOperationException("TODO");
        }

        public User build() {
            throw new UnsupportedOperationException("TODO");
        }
    }
}
