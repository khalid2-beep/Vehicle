import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class FleetApp {
    private List<Vehicle> vehicles = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    public void run() {
        int choice;
        do {
            printMenu();
            choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> printAllVehicles();
                case 2 -> addCar();
                case 3 -> addBus();
                case 4 -> showTotalInsuranceFees();
                case 5 -> showVehiclesOlderThan();
                case 6 -> performServiceForAll();
                case 7 -> System.out.println("Goodbye!");
                default -> System.out.println("Invalid choice.");
            }
        } while (choice != 7);
    }

    private void printMenu() {
        System.out.println("\nFleet Management System");
        System.out.println("1. Print all vehicles");
        System.out.println("2. Add new car");
        System.out.println("3. Add new bus");
        System.out.println("4. Show total yearly insurance fees");
        System.out.println("5. Show vehicles older than N years");
        System.out.println("6. Perform service for all vehicles");
        System.out.println("7. Quit");
    }

    private int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Invalid input. Enter a number: ");
            sc.next();
        }
        int val = sc.nextInt();
        sc.nextLine();
        return val;
    }

    private void printAllVehicles() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles in the fleet.");
        } else {
            vehicles.forEach(System.out::println);
        }
    }

    private void addCar() {
        System.out.println("--- Add New Car ---");
        System.out.print("Model: ");
        String model = sc.nextLine().trim();
        int year = readInt("Year: ");
        double basePrice = readDouble("Base price: ");
        int doors = readInt("Number of doors (2-5): ");
        try {
            Car car = new Car(model, year, basePrice, doors);
            vehicles.add(car);
            System.out.println("Car added successfully. ID: " + car.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private void addBus() {
        System.out.println("--- Add New Bus ---");
        System.out.print("Model: ");
        String model = sc.nextLine().trim();
        int year = readInt("Year: ");
        double basePrice = readDouble("Base price: ");
        int capacity = readInt("Passenger capacity (>=10): ");
        try {
            Bus bus = new Bus(model, year, basePrice, capacity);
            vehicles.add(bus);
            System.out.println("Bus added successfully. ID: " + bus.getId());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            System.out.print("Invalid input. Enter a number: ");
            sc.next();
        }
        double val = sc.nextDouble();
        sc.nextLine();
        return val;
    }

    private void showTotalInsuranceFees() {
        double total = 0;
        for (Vehicle v : vehicles) {
            total += v.calculateInsuranceFee();
        }
        System.out.printf("Total yearly insurance fees: %.2f\n", total);
    }

    private void showVehiclesOlderThan() {
        int currentYear = readInt("Enter current year: ");
        int n = readInt("Show vehicles older than N years: ");
        boolean found = false;
        for (Vehicle v : vehicles) {
            if (v.getAge(currentYear) > n) {
                System.out.println(v);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No vehicles older than " + n + " years.");
        }
    }

    private void performServiceForAll() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicles to service.");
            return;
        }
        System.out.println("Performing service for all vehicles:");
        for (Vehicle v : vehicles) {
            v.performService();  // polymorphic call
        }
    }

    public static void main(String[] args) {
        new FleetApp().run();
    }
}