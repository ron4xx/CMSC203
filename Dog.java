
import java.util.Objects;

public class Dog implements Animal, Cloneable {

    private String name;
    private int age;
    protected String species;
    protected String color;

    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println(name + " is running.");
    }

    @Override
    public void makeSound() {
        System.out.println("Woof! Woof!");
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public Dog clone() {
        return new Dog(name, age, species, color);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Dog other = (Dog) obj;

        return age == other.age
                && Objects.equals(name, other.name)
                && Objects.equals(species, other.species)
                && Objects.equals(color, other.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    @Override
    public String toString() {
        return String.format(
                "Dog [Name: %s, Age: %d, Species: %s, Color: %s]",
                name, age, species, color);
    }
}
