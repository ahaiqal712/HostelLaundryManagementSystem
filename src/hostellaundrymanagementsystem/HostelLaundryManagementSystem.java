package hostellaundrymanagementsystem;

/**
 *
 * CB25074, CB24044, CB25080, CA23112
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import javax.swing.SwingUtilities;

public class HostelLaundryManagementSystem {

    public static void main(String[] args) {
        if (args.length > 0) {
            if (args.length == 1 && "--console".equalsIgnoreCase(args[0])) {
                runConsoleMenu(args);
                return;
            }
            if (args.length != 1 || !"--gui".equalsIgnoreCase(args[0])) {
                System.err.println("Usage: java -jar HostelLaundryManagementSystem.jar [--gui|--console]");
                System.exit(2);
            }
        }

        SwingUtilities.invokeLater(() -> new LaundryGUI().setVisible(true));
    }

    public static void runConsoleMenu(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Initialize shared system data
        List<Machine> machines = new ArrayList<>();

        machines.add(MachineFactory.createMachineByVariant("Washer", "M01", "8KG"));
        machines.add(MachineFactory.createMachineByVariant("Dryer", "D01", "8KG"));


        List<Booking> bookings = new ArrayList<>();
        List<Payment> payments = new ArrayList<>();

        // Create sample Student account
        Student sampleStudent = new Student(
            "Ali Bin Ahmad",
            "U1001",
            "012-3456789",
            "pass123",
            "ST202601"
        );

        sampleStudent.register();

        // Create sample Admin account
        Admin sampleAdmin = new Admin(
            "Siti Aminah",
            "A2001",
            "019-8765432",
            "admin123",
            "AD01"
        );

        sampleAdmin.register();

        int choice = 0;

        // Main Menu
        do {

            System.out.println("\n================================");
            System.out.println(" HOSTEL LAUNDRY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Student");
            System.out.println("2. Admin");
            System.out.println("3. Payment Module (Test / View Receipts)");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            // Input validation
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                // Student Login
                case 1:

                    System.out.println("\n--- STUDENT LOGIN ---");

                    System.out.print("Enter Student User ID: ");
                    String sUserId = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String sPass = scanner.nextLine();

                    if (sampleStudent.login(sUserId, sPass)) {

                        StudentInterface studentUI =
                            new StudentInterface(
                                sampleStudent,
                                machines,
                                bookings,
                                payments
                            );

                        studentUI.displayMenu(scanner);

                    }

                    break;

                // Admin Login
                case 2:

                    System.out.println("\n--- ADMIN LOGIN ---");

                    System.out.print("Enter Admin User ID: ");
                    String aUserId = scanner.nextLine();

                    System.out.print("Enter Password: ");
                    String aPass = scanner.nextLine();

                    if (sampleAdmin.login(aUserId, aPass)) {

                        AdminInterface adminUI =
                            new AdminInterface(
                                sampleAdmin,
                                machines,
                                bookings,
                                payments
                            );

                        adminUI.displayMenu(scanner);

                    }

                    break;

                case 3:
                    handlePaymentMenu(scanner, payments);
                    break;

                case 4:
                    System.out.println("Exiting Hostel Laundry Management System. Thankyou and Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2, 3, or 4.");
            }

        } while (choice != 4);
        
        scanner.close();
    }

    private static void handlePaymentMenu(Scanner scanner, List<Payment> payments) {
        int payChoice = 0;
        do {
            System.out.println("\n--- PAYMENT ---");
            System.out.println("1. Make a New Payment");
            System.out.println("2. View All Payments & Receipts");
            System.out.println("3. Back to Main Menu");
            System.out.print("Enter your choice: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine();
                continue;
            }
            payChoice = scanner.nextInt();
            scanner.nextLine();

            switch (payChoice) {
                case 1:
                    String payId = String.format("PAY%03d", payments.size() + 1);
                    System.out.print("Enter laundry amount (RM): ");
                    if (!scanner.hasNextDouble()) {
                        System.out.println("Invalid amount.");
                        scanner.nextLine();
                        break;
                    }
                    double amount = scanner.nextDouble();
                    scanner.nextLine();

                    System.out.println("Select Payment Method:");
                    System.out.println("1. QR Pay / E-Wallet");
                    System.out.println("2. Debit / Credit Card");
                    System.out.println("3. Cash");
                    System.out.print("Choice: ");
                    String method = "E-Wallet";
                    if (scanner.hasNextInt()) {
                        int mChoice = scanner.nextInt();
                        scanner.nextLine();
                        if (mChoice == 2) {
                            method = "Card";
                        } else if (mChoice == 3) {
                            method = "Cash";
                        }
                    } else {
                        scanner.nextLine();
                    }

                    Payment newPayment = new Payment(payId, amount, "Paid");
                    newPayment.setPaymentMethod(method);
                    payments.add(newPayment);

                    System.out.println("Payment successful!");
                    newPayment.DisplayReceipt();
                    break;

                case 2:
                    if (payments.isEmpty()) {
                        System.out.println("No payment records yet.");
                    } else {
                        for (int i = 0; i < payments.size(); i++) {
                            System.out.println((i + 1) + ". " + payments.get(i).toString());
                        }
                        System.out.print("Enter number to display full receipt (0=skip): ");
                        if (scanner.hasNextInt()) {
                            int index = scanner.nextInt();
                            scanner.nextLine();
                            if (index >= 1 && index <= payments.size()) {
                                payments.get(index - 1).DisplayReceipt();
                            }
                        } else {
                            scanner.nextLine();
                        }
                    }
                    break;

                case 3:
                    System.out.println("Returning to Main Menu...");
                    break;

                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        } while (payChoice != 3);
    }
}
