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
public class Student extends User {

    // Attribute
    private String studentId;

    // Constructor
    public Student(String fullName, String userId, String userPhoneNum,
                   String password, String studentId) {

        super(fullName, userId, userPhoneNum, password);
        this.studentId = studentId;
    }

    // Getter and Setter
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    // Make Booking
    public Booking makeBooking(Machine machine, String slot) {

        if (machine == null) {
            System.out.println("Invalid machine.");
            return null;
        }

        if (machine.getStatus() != MachineStatus.AVAILABLE) {
            System.out.println("Machine is not available for booking.");
            return null;
        }

        machine.updateStatus(MachineStatus.RESERVED);

        Booking booking = new Booking(
            "BK-" + System.currentTimeMillis() % 10000,
            this,
            machine,
            slot
        );

        System.out.println("Booking created successfully.");
        System.out.println(booking.getBookingDetails());

        return booking;
    }

    // Book Machine
    public Booking book(Machine machine) {
        return makeBooking(machine, "Default Slot");
    }

    // Make Payment
    public Payment makePayment(Booking booking) {

        if (booking == null) {
            System.out.println("No valid booking found to pay.");
            return null;
        }

        if (booking.isPaid()) {
            System.out.println("This booking has already been paid.");
            return null;
        }

        booking.setPaid(true);
        booking.confirmBooking();
        
        double fee = (booking.getMachine() != null)
                ? booking.getMachine().getPricePerCycle()
                : 5.00;

        Payment payment = new Payment(
            "PAY-" + System.currentTimeMillis() % 10000,
            booking,
            fee
        );

        System.out.println("Payment completed successfully.");
        System.out.println(payment.getPaymentDetails());

        return payment;
    }

    // Check Machine Availability
    public void checkAvailability(String date, String time, List<Machine> machines) {

        System.out.println("\n--- Available Machines on " + date
                           + " at " + time + " ---");

        boolean found = false;

        for (Machine machine : machines) {

            if (machine.getStatus() == MachineStatus.AVAILABLE) {
                System.out.println(machine);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No machines available for the selected date and time.");
        }
    }

    // Display Student Details
    @Override
    public String getUserDetails() {
        return super.getUserDetails() + " | Student ID: " + studentId;
    }
}

   
