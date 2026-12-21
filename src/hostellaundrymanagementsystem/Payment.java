/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hostellaundrymanagementsystem;

/**
NAME : HASYA FILZAH BINTI FARID KAMIL
ID : CB25080
 */
public class Payment {
    private String paymentID, paymentMethod, paymentStatus;
    private double amount;
    private Booking booking;

    public Payment(){
        this.paymentID = "PAY000";
        this.amount = 0.0;
        this.paymentMethod = "Not Selected";
        this.paymentStatus = "Pending";
    }
    
    public Payment(String paymentID, double amount, String paymentStatus) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentMethod = "Not Selected";
        this.paymentStatus = paymentStatus;
    }
    
    //use in student.java
    public Payment(String paymentID, Booking booking, double amount) {
        this.paymentID = paymentID;
        this.booking = booking;
        this.amount = amount;
        this.paymentMethod = "Not Selected";
        this.paymentStatus = "Paid";
    }   
    
    public String getPaymentDetails() {
        String bookingInfo = (booking != null) ? " | Booking ID: " + booking.getBookingID() : "";
        return toString() + bookingInfo;
    }
    
    public String getPaymentID() {
        return paymentID;
    }

    public double getAmount() {
        return amount;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }
    
    public Booking getBooking() {
        return booking;
    }
    
    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }
    
    public void setPayment(Payment payment) {
        if (payment != null) {
            this.paymentID = payment.paymentID;
            this.amount = payment.amount;
            this.paymentMethod = payment.paymentMethod;
            this.paymentStatus = payment.paymentStatus;
        }
    }

    public void DisplayReceipt() {
        System.out.println("\n==========================================");
        System.out.println("             PAYMENT RECEIPT              ");
        System.out.println("==========================================");
        System.out.println("Payment ID     : " + paymentID);
        if (booking != null) {
            System.out.println("Booking ID     : " + booking.getBookingID());
        }
        System.out.printf("Amount Paid    : RM %.2f%n", amount);
        System.out.println("Payment Method : " + paymentMethod);
        System.out.println("Payment Status : " + paymentStatus);
        System.out.println("==========================================");
    }

    @Override
    public String toString() {
        return String.format("Payment ID: %s | Amount: RM %.2f | Method: %s | Status: %s",
                paymentID, amount, paymentMethod, paymentStatus);
    }
}
