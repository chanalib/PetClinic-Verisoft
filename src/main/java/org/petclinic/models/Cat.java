package org.petclinic.models;

public class Cat extends Pet {
    private String color;

    public Cat(String name, int age, String color) {
        super(name, age, "Cat");
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    @Override
    public String makeSound() {
        return "Meow!";
    }

    @Override
    public String eat() {
        return "Cat food";
    }

    @Override
    public String toString() {
        return "Cat{name='" + getName() + "', age=" + getAge() + ", color='" + color + "'}";
    }
}
