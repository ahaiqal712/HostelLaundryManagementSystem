/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hostellaundrymanagementsystem;

/**
 *
 *  CB25074 NURUL ASYIKIN BINTI AHMAD SUFIAN
 */

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class StudentInterface {

    //Attributes
    private Student student;
    private List<Machine> machines;
    private List<Booking> allBookings;
    private List<Payment> allPayments;
    private List<Booking> sessionBookings;

    // Constructor
    public StudentInterface(Student student, List<Machine> machines,
                            List<Booking> allBookings, List<Payment> allPayments) {

        this.student = student;
        this.machines = machines;
        this.allBookings = allBookings;
        this.allPayments = allPayments;
        this.sessionBookings = new ArrayList<>();
    }

    // Display Menu
    public void displayMenu(Scanner scanner) {

        int choice = 0;

        do {
            System.out.println("\n================================");
            System.out.println("         STUDENT MENU");
            System.out.println("================================");
            System.out.println("1. Check Machine Availability");
            System.out.println("2. Make Booking");
            System.out.println("3. Make Payment");
            System.out.println("4. View Session Booking");
            System.out.println("5. View Session Booking Machine Status");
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
                    System.out.print("Enter Date (e.g., 2026-12-10): ");
                    String date = scanner.nextLine();

                    System.out.print("Enter Time (e.g., 10:00 AM): ");
                    String time = scanner.nextLine();

                    checkAvailability(date, time);
                    break;

                case 2:
                    System.out.print("Enter Machine ID to book (e.g., M01): ");
                    String mId = scanner.nextLine();

                    Machine selected = findMachineById(mId);

                    if (selected != null) {

                        System.out.print("Enter Date: ");
                        String bDate = scanner.nextLine();

                        System.out.print("Enter Time: ");
                        String bTime = scanner.nextLine();

                        makeBooking(selected, bDate, bTime);

                    } else {
                        System.out.println("Machine not found.");
                    }
                    break;

                case 3:
                    if (sessionBookings.isEmpty()) {
                        System.out.println("No booking in current session to pay for.");
                    } else {

                        Booking latest = sessionBookings.get(sessionBookings.size() - 1);

                        if (latest.isPaid()) {
                            System.out.println("This booking has already been paid.");
                        } else {
                            makePayment(latest);
                        }
                    }
                    break;

                case 4:
                    viewSessionBooking();
                    break;

                case 5:
                    viewSessionBookingMachineStatus();
                    break;

                case 6:
                    System.out.println("Logging out of Student session...");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }

        } while (choice != 6);
    }
    
    
    //Make check-book-pay flow continuous
    public void checkAvailabilityAndBook(Scanner scanner, String date, String time) {
        checkAvailability(date, time);

        System.out.print("\nWould you like to book one of these available machines now for "
                + date + " at " + time + "? (y/n): ");
        String bookAnswer = scanner.nextLine().trim();

        if (!bookAnswer.equalsIgnoreCase("y") && !bookAnswer.equalsIgnoreCase("yes")) {
            return;
        }

        System.out.print("Enter Machine ID to book (e.g., M01): ");
        String mId = scanner.nextLine().trim();
        Machine selected = findMachineById(mId);

        if (selected == null) {
            System.out.println("Machine not found.");
            return;
        }

        Booking createdBooking = makeBooking(selected, date, time);
        if (createdBooking == null) {
            return;
        }

        System.out.print("\nProceed to payment for this booking now? (y/n): ");
        String payAnswer = scanner.nextLine().trim();

        if (payAnswer.equalsIgnoreCase("y") || payAnswer.equalsIgnoreCase("yes")) {
            makePayment(createdBooking);
        } else {
            System.out.println("Booking saved as unpaid. You can pay later from option 3.");
        }
    }
    
    // Make Booking
    public Booking makeBooking(Machine machine, String date, String time) {

        String slot = date + " " + time;

        Booking booking = student.makeBooking(machine, slot);

        if (booking != null) {

            sessionBookings.add(booking);
            allBookings.add(booking);

            System.out.println("Booking saved successfully.");
        }

        return booking;
    }

    // Make Payment
    public Payment makePayment(Booking booking) {

        Payment payment = student.makePayment(booking);

        if (payment != null) {

            allPayments.add(payment);

            System.out.println("Payment record saved successfully.");
        }

        return payment;
    }

    // Check machine availability
    public void checkAvailability(String date, String time) {
        
        student.checkAvailability(date, time, machines);
    }

    // View session booking
    public void viewSessionBooking() {

        System.out.println("\n--- Your Session Bookings ---");

        if (sessionBookings.isEmpty()) {
            System.out.println("No bookings made in this session.");
            return;
        }

        for (Booking booking : sessionBookings) {
            System.out.println(booking.getBookingDetails());
        }
    }

    // View session booking 
    public void viewSessionBookingMachineStatus() {

        System.out.println("\n--- Session Booked Machine Status ---");

        if (sessionBookings.isEmpty()) {
            System.out.println("No active machine bookings in this session.");
            return;
        }

        for (Booking booking : sessionBookings) {

            Machine machine = booking.getMachine();

            System.out.println("Machine ID: " + machine.getMachineID()
                + " (" + machine.getMachineType() + ") -> Status: "
                + machine.getStatus());
        }
    }

    
    private Machine findMachineById(String id) {

        for (Machine machine : machines) {

            if (machine.getMachineId().equalsIgnoreCase(id)) {
                return machine;
            }
        }

        return null;
    }
}


