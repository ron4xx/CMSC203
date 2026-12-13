
import java.util.Objects;

public class Horse implements Animal {

    private String name;
    private int age;
    private String species;
    private String color;

    // Constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    @Override
    public void move() {
        System.out.println("The horse is running.");
    }

    @Override
    public void makeSound() {
        System.out.println("The horse neighs.");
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

        Horse horse = (Horse) obj;

        return age == horse.age
                && Objects.equals(name, horse.name)
                && Objects.equals(species, horse.species)
                && Objects.equals(color, horse.color);
    }

    @Override
    public String toString() {
        return String.format(
                "Name: %s\nAge: %d\nSpecies: %s\nColor: %s",
                name, age, species, color);
    }
}
