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
                    String type = scanner.nextLine();

                    addMachine(type);
                    break;

                case 2:
                    System.out.print("Enter Machine ID to update: ");
                    String updateId = scanner.nextLine();

                    Machine mToUpdate = findMachineById(updateId);

                    if (mToUpdate != null) {
                        updateMachine(mToUpdate);
                    } else {
                        System.out.println("Machine not found.");
                    }
                    break;

                case 3:
                    System.out.print("Enter Machine ID: ");
                    String statusId = scanner.nextLine();

                    Machine mStatus = findMachineById(statusId);

                    if (mStatus != null) {

                        System.out.print("Enter new status "
                                + "(Available / Booked / In Use / Maintenance): ");

                        String newStatus = scanner.nextLine();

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

    // Add Machine via MachineFactory
    public Machine addMachine(String type) {

        if (type == null ||
                (!type.equalsIgnoreCase("Washer")
                && !type.equalsIgnoreCase("Dryer"))) {

            System.out.println("Invalid machine type.");
            return null;
        }

        String newId = String.format("M%02d", machines.size() + 1);

        try {
            Machine newMachine = MachineFactory.createMachine(type, newId);
            return admin.addMachine(newMachine, machines);
        } catch (IllegalArgumentException ex) {
            System.out.println(ex.getMessage());
            return null;
        }
    }
    
    //Update Machine type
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

    

