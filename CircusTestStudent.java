
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class CircusTestStudent {

    @Test
    void testAddAnimal() {
        Circus circus = new Circus();
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");

        circus.addAnimal(dog);

        assertEquals(1, circus.getAnimals().size());
        assertEquals("Shila", circus.getAnimals().get(0).getName());
    }

    @Test
    void testSortAnimalsByAge() {
        Circus circus = new Circus();

        circus.addAnimal(new Dog("Max", 5, "Bulldog", "Brown"));
        circus.addAnimal(new Dog("Buddy", 2, "Poodle", "White"));
        circus.addAnimal(new Dog("Rocky", 4, "Boxer", "Black"));

        circus.sortAnimalsByAge();

        assertEquals("Buddy", circus.getAnimals().get(0).getName());
        assertEquals("Rocky", circus.getAnimals().get(1).getName());
        assertEquals("Max", circus.getAnimals().get(2).getName());
    }

    @Test
    void testSortAnimalsByName() {
        Circus circus = new Circus();

        circus.addAnimal(new Dog("Rocky", 4, "Boxer", "Black"));
        circus.addAnimal(new Dog("Buddy", 2, "Poodle", "White"));
        circus.addAnimal(new Dog("Max", 5, "Bulldog", "Brown"));

        circus.sortAnimalsByName();

        assertEquals("Buddy", circus.getAnimals().get(0).getName());
        assertEquals("Max", circus.getAnimals().get(1).getName());
        assertEquals("Rocky", circus.getAnimals().get(2).getName());
    }

    @Test
    void testAddPersonAndBuilding() {
        Circus circus = new Circus();

        circus.addPerson(new Clerk("John", 30, 5, "Manager"));
        circus.addBuilding(new Arena("Blue", 100.0, 50.0));

        assertEquals(1, circus.getPersons().size());
        assertEquals(1, circus.getBuildings().size());
    }

    @Test
    void testSearchAnimalByName() {
        Circus circus = new Circus();
        circus.addAnimal(new Dog("Shila", 3, "Golden Retriever", "Brown"));

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream originalOutput = System.out;

        try {
            System.setOut(new PrintStream(output));
            circus.searchAnimalByName("Shila");
        } finally {
            System.setOut(originalOutput);
        }

        assertTrue(output.toString().contains("Shila"));
    }
}
