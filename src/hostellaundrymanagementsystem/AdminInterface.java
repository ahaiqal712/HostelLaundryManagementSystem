/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hostellaundrymanagementsystem;

/**
 *
 * CB25074 NURUL ASYIKIN BINTI AHMAD SUFIAN
 */
import java.util.List;
import java.util.Scanner;

public class AdminInterface {

    // Attributes
    private Admin admin;
    private List<Machine> machines;
    private List<Booking> allBookings;
    private List<Payment> allPayments;

    // Constructor
    public AdminInterface(Admin admin, List<Machine> machines,
                          List<Booking> allBookings, List<Payment> allPayments) {

        this.admin = admin;
        this.machines = machines;
        this.allBookings = allBookings;
        this.allPayments = allPayments;
    }

    // Display Admin Menu
    public void displayMenu(Scanner scanner) {

        int choice = 0;

        do {
            System.out.println("\n================================");
            System.out.println("          ADMIN MENU");
            System.out.println("================================");
            System.out.println("1. Add Machine");
            System.out.println("2. Update Machine");
            System.out.println("3. Update Machine Status");
            System.out.println("4. View Bookings");
            System.out.println("5. Check Payments");
            System.out.println("6. Logout");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Machine Type (Washer / Dryer): ");
                    String type = scanner.nextLine().trim();

                    addMachine(scanner, type);
                    break;

                case 2:
                    System.out.print("Enter Machine ID to update: ");
                    String updateId = scanner.nextLine().trim();

                    Machine mToUpdate = findMachineById(updateId);

                    if (mToUpdate != null) {
                        updateMachine(mToUpdate);
                    } else {
                        System.out.println("Machine not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Machine ID: ");
                    String statusId = scanner.nextLine().trim();

                    Machine mStatus = findMachineById(statusId);

                    if (mStatus != null) {

                        System.out.print("Enter new status "
                                + "(Available / Booked / In Use / Maintenance): ");

                        String newStatus = scanner.nextLine().trim();

                        updateMachineStatus(mStatus, newStatus);

                    } else {
                        System.out.println("Machine not found.");
                    }
                    break;

                case 4:
                    viewBooking();
                    break;

                case 5:
                    checkPayment();
                    break;

                case 6:
                    System.out.println("Logging out of Admin session...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);
    }

    // Add Machine with preset or custom capacity/price/duration
    public Machine addMachine(Scanner scanner, String type) {

        if (!isValidMachineType(type)) {
            System.out.println("Invalid machine type.");
            return null;
        }

        String newId = generateNextMachineId();

        System.out.println("\nSelect Machine Configuration for " + newId + ":");
        System.out.println("1. 8KG  (Washer RM5.00 / Dryer RM4.00)");
        System.out.println("2. 12KG (Washer RM7.50 / Dryer RM6.00)");
        System.out.println("3. 16KG (Washer RM10.00 / Dryer RM8.00)");
        System.out.println("4. Custom capacity, duration, and price");
        System.out.print("Enter option (1-4): ");

        if (!scanner.hasNextInt()) {
            System.out.println("Invalid option. Machine was not added.");
            scanner.nextLine();
            return null;
        }

        int option = scanner.nextInt();
        scanner.nextLine();

        try {
            Machine newMachine;

            switch (option) {
                case 1:
                    newMachine = MachineFactory.createMachineByVariant(type, newId, "8KG");
                    break;
                case 2:
                    newMachine = MachineFactory.createMachineByVariant(type, newId, "12KG");
                    break;
                case 3:
                    newMachine = MachineFactory.createMachineByVariant(type, newId, "16KG");
                    break;
                case 4:
                    System.out.print("Enter custom capacity (kg): ");
                    double capacity = Double.parseDouble(scanner.nextLine().trim());

                    System.out.print("Enter custom price per cycle (RM): ");
                    double price = Double.parseDouble(scanner.nextLine().trim());

                    System.out.print("Enter cycle duration (minutes): ");
                    int duration = Integer.parseInt(scanner.nextLine().trim());

                    newMachine = MachineFactory.createMachine(type, newId, price, capacity, duration);
                    break;
                default:
                    System.out.println("Invalid option. Machine was not added.");
                    return null;
            }

            return admin.addMachine(newMachine, machines);

        } catch (NumberFormatException ex) {
            System.out.println("Invalid numeric input. Machine was not added.");
            return null;
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
            return null;
        }
    }

    // Keep 1-arg overload for backward compatibility (defaults to 8KG)
    public Machine addMachine(String type) {

        if (!isValidMachineType(type)) {
            System.out.println("Invalid machine type.");
            return null;
        }

        String newId = generateNextMachineId();

        try {
            Machine newMachine = MachineFactory.createMachineByVariant(type, newId, "8KG");
            return admin.addMachine(newMachine, machines);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
            return null;
        }
    }

    // Update Machine type
    public void updateMachine(Machine machine) {

        String newType = machine.getMachineType().equalsIgnoreCase("Washing Machine")
                ? "Dryer"
                : "Washer";

        admin.updateMachine(machine, newType, machines);
    }

    // Update Machine Status
    public void updateMachineStatus(Machine machine, String status) {

        if (status == null ||
                (!status.equalsIgnoreCase("Available")
                && !status.equalsIgnoreCase("Booked")
                && !status.equalsIgnoreCase("In Use")
                && !status.equalsIgnoreCase("Maintenance"))) {

            System.out.println("Invalid machine status.");
            return;
        }

        admin.updateMachineStatus(machine, status);
    }

    // View Booking
    public void viewBooking() {

        admin.viewBooking(allBookings);
    }

    // Check Payment
    public void checkPayment() {

        admin.checkPayment(allPayments);
    }

    private boolean isValidMachineType(String type) {
        return type != null
                && (type.equalsIgnoreCase("Washer") || type.equalsIgnoreCase("Dryer"));
    }

    private String generateNextMachineId() {
        int nextNum = machines.size() + 1;
        String candidate = String.format("M%02d", nextNum);

        while (findMachineById(candidate) != null) {
            nextNum++;
            candidate = String.format("M%02d", nextNum);
        }
        return candidate;
    }

    // Find Machine by ID
    private Machine findMachineById(String id) {

        for (Machine machine : machines) {

            if (machine.getMachineId().equalsIgnoreCase(id)) {
                return machine;
            }
        }

        return null;
    }
}
