
import java.util.Objects;

public class Lion implements Animal {

    private String name;
    private int age;
    private String species;
    private String color;

    // Constructor
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println("The lion is walking.");
    }

    @Override
    public void makeSound() {
        System.out.println("Roar!");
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
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Lion lion = (Lion) obj;

        return age == lion.age
                && Objects.equals(name, lion.name)
                && Objects.equals(species, lion.species)
                && Objects.equals(color, lion.color);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age, species, color);
    }

    @Override
    public String toString() {
        return String.format(
                "Name: %s\nAge: %d\nSpecies: %s\nColor: %s",
                name, age, species, color);
    }
}
