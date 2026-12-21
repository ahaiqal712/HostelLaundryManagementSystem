/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hostellaundrymanagementsystem;

/**
 *
 * @author CB25044
 */
public class Booking {

    // attributes 
    private String bookingID;
    private String date;
    private String timeSlot;
    private String bookingStatus;

    // Additional attributes
    private Student student;
    private Machine machine;
    private boolean payments;

    // Constructor
    public Booking(String bookingID, Student student,
                   Machine machine, String slot) {

        this.bookingID = bookingID;
        this.student = student;
        this.machine = machine;

        // Separate date and time
        int spaceIndex = slot.indexOf(" ");

        if (spaceIndex != -1) {
            this.date = slot.substring(0, spaceIndex);
            this.timeSlot = slot.substring(spaceIndex + 1);
        } else {
            this.date = slot;
            this.timeSlot = "";
        }

        this.bookingStatus = "Pending";
        this.payments = false;
    }

    // Create Booking
    public void createBooking() {
        bookingStatus = "Pending";
        System.out.println("Booking created successfully!");
    }

    // Cancel Booking
    public void cancelBooking() {
        bookingStatus = "Cancelled";
        System.out.println("Booking cancelled successfully!");
    }

    // Confirm Booking
    public void confirmBooking() {
        bookingStatus = "Confirmed";
        System.out.println("Booking confirmed successfully!");
    }

    // Get Booking Details
    public String getBookingDetails() {
        return "Booking ID: " + bookingID
                + "\nStudent: " + student.getFullName()
                + "\nMachine ID: " + machine.getMachineID()
                + "\nDate: " + date
                + "\nTime: " + timeSlot
                + "\nBooking Status: " + bookingStatus
                + "\nPayment: " + (payments ? "Paid" : "Unpaid");
    }

    // Getters and Setters
    public boolean isPaid() {
        return payments;
    }

    public void setPaid(boolean paid) {
        this.payments = paid;
    }
    
    public String getBookingID() {
        return bookingID;
    }

    public void setBookingID(String bookingID) {
        this.bookingID = bookingID;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getTimeSlot() {
        return timeSlot;
    }

    public void setTimeSlot(String timeSlot) {
        this.timeSlot = timeSlot;
    }

    public String getBookingStatus() {
        return bookingStatus;
    }

    public void setBookingStatus(String bookingStatus) {
        this.bookingStatus = bookingStatus;
    }

    public Student getStudent() {
        return student;
    }

    public Machine getMachine() {
        return machine;
    }

    public boolean isPayments() {
        return payments;
    }

    public void setPayments(boolean payments) {
        this.payments = payments;
    }
}

