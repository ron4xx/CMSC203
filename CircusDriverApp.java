
import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {

    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");

                int choice = 0;
                boolean validInput = false;

                while (!validInput) {
                    try {
                        choice = validateInput(scanner);
                        scanner.nextLine();
                        validInput = true;
                    } catch (CustomInputMismatchException e) {
                        System.out.println(e.getMessage());
                        System.out.print("Choose an option: ");
                    }
                }

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("---------------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("---------------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("---------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose a number from 1 to 11.");
                }

            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static int validateInput(Scanner scanner)
            throws CustomInputMismatchException {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine();
            throw new CustomInputMismatchException(
                    "Invalid input. Please enter a whole number.");
        }
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                double value = Double.parseDouble(input);

                if (Double.isNaN(value) || Double.isInfinite(value)) {
                    System.out.println("Please enter a valid number.");
                } else {
                    return value;
                }
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }

    private static void handleAddAnimal(Circus circus, Scanner scanner) {
        System.out.println("\nSelect animal type:");
        System.out.println("1. Dog");
        System.out.println("2. Bird");
        System.out.println("3. Horse");
        System.out.println("4. Lion");

        int choice = readInt(scanner, "Enter your choice: ");

        if (choice < 1 || choice > 4) {
            System.out.println("Invalid animal type.");
            return;
        }

        System.out.print("Enter animal name: ");
        String name = scanner.nextLine();

        int age = readInt(scanner, "Enter animal age: ");

        if (age < 0) {
            System.out.println("Age cannot be negative.");
            return;
        }

        System.out.print("Enter animal species: ");
        String species = scanner.nextLine();

        System.out.print("Enter animal color: ");
        String color = scanner.nextLine();

        Animal animal;

        switch (choice) {
            case 1:
                animal = new Dog(name, age, species, color);
                break;
            case 2:
                animal = new Bird(name, age, species, color);
                break;
            case 3:
                animal = new Horse(name, age, species, color);
                break;
            default:
                animal = new Lion(name, age, species, color);
                break;
        }

        circus.addAnimal(animal);
        System.out.println("Animal added successfully!");
    }

    private static void handleAddPerson(Circus circus, Scanner scanner) {
        System.out.println("\nSelect person type:");
        System.out.println("1. Clerk");
        System.out.println("2. Acrobatic");

        int choice = readInt(scanner, "Enter your choice: ");

        if (choice < 1 || choice > 2) {
            System.out.println("Invalid person type.");
            return;
        }

        System.out.print("Enter person's name: ");
        String name = scanner.nextLine();

        int age = readInt(scanner, "Enter person's age: ");
        int yearsWorked = readInt(scanner, "Enter years worked: ");

        if (age < 0 || yearsWorked < 0) {
            System.out.println("Age and years worked cannot be negative.");
            return;
        }

        System.out.print("Enter job: ");
        String job = scanner.nextLine();

        Person person;

        if (choice == 1) {
            person = new Clerk(name, age, yearsWorked, job);
        } else {
            person = new Acrobatic(name, age, yearsWorked, job);
        }

        circus.addPerson(person);
        System.out.println("Person added successfully!");
    }

    private static void handleAddBuilding(Circus circus, Scanner scanner) {
        System.out.println("\nSelect building type:");
        System.out.println("1. Arena");
        System.out.println("2. Ticketing Office");

        int choice = readInt(scanner, "Enter your choice: ");

        if (choice < 1 || choice > 2) {
            System.out.println("Invalid building type.");
            return;
        }

        System.out.print("Enter building color: ");
        String color = scanner.nextLine();

        double length = readDouble(scanner, "Enter building length: ");
        double width = readDouble(scanner, "Enter building width: ");

        if (length <= 0 || width <= 0) {
            System.out.println("Length and width must be greater than zero.");
            return;
        }

        Building building;

        if (choice == 1) {
            building = new Arena(color, length, width);
        } else {
            building = new TicketingOffice(color, length, width);
        }

        circus.addBuilding(building);
        System.out.println("Building added successfully!");
    }

    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        double basePrice = readDouble(scanner, "\nEnter ticket base price: ");

        if (basePrice <= 0) {
            System.out.println("Ticket base price must be greater than zero.");
            return;
        }

        ticketDetails.append(
                String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {

            System.out.println("\nSelect day of the week:");

            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];

                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n",
                            i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }

            int dayChoice = readInt(scanner, "\nEnter your choice: ");

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid day. Please try again.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");

            int customerType = readInt(scanner, "\nEnter your choice: ");

            double customerDiscount;
            String customerTypeName;

            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "Child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "Student";
                    break;
                case 3:
                    customerDiscount = 0.0;
                    customerTypeName = "Adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "Senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");

            int seatLocation = readInt(scanner, "\nEnter your choice: ");

            if (seatLocation < 1 || seatLocation > 3) {
                System.out.println("Invalid seat location. Please try again.");
                continue;
            }

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            int numberOfTickets = readInt(scanner, "Enter number of tickets: ");

            if (numberOfTickets <= 0) {
                System.out.println("Number of tickets must be greater than zero.");
                continue;
            }

            // Calculate the combined discount and ticket price.
            double totalDiscount = dayDiscount + customerDiscount + seatDiscount;
            double pricePerTicket = basePrice * seatMultiplier
                    * (1 - totalDiscount);

            double batchTotal = pricePerTicket * numberOfTickets;

            totalAmount += batchTotal;

            ticketDetails.append(String.format(
                    "Day: %s | Customer: %s | Seat: %s%n",
                    selectedDay,
                    customerTypeName,
                    seatLocation == 1 ? "Lower level"
                            : seatLocation == 2 ? "T-level" : "Upper level"));

            ticketDetails.append(String.format(
                    "Quantity: %d | Day discount: %.0f%% | Customer discount: %.0f%% | Seat discount: %.0f%%%n",
                    numberOfTickets,
                    dayDiscount * 100,
                    customerDiscount * 100,
                    seatDiscount * 100));

            ticketDetails.append(String.format(
                    "Price per ticket: $%.2f | Batch total: $%.2f%n%n",
                    pricePerTicket, batchTotal));

            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim();

            addMoreTickets = response.equalsIgnoreCase("y");
        }

        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }
}
