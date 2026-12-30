/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hostellaundrymanagementsystem;
/**
 *CB25080 HASYA FILZAH BINTI FARID KAMIL
 */
public class Payment {
    private String paymentID;
    private double amount;
    private String paymentMethod;
    private String paymentStatus;

    public Payment() {
        this.paymentID = "PAY000";
        this.amount = 0.0;
        this.paymentMethod = "QR Payment";
        this.paymentStatus = "Pending";
    }

    public Payment(String paymentID, double amount, String paymentStatus) {
        this.paymentID = paymentID;
        this.amount = amount;
        this.paymentMethod = "QR Payment";
        this.paymentStatus = paymentStatus;
    }

    public String getPaymentID() {
        return paymentID;
    }

    public void setPaymentID(String paymentID) {
        this.paymentID = paymentID;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount >= 0.0) {
            this.amount = amount;
        }
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = "QR Payment";
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        if (paymentStatus != null && !paymentStatus.trim().isEmpty()) {
            this.paymentStatus = paymentStatus.trim();
        }
    }

    public void setPayment(Payment payment) {
        if (payment != null) {
            this.paymentID = payment.paymentID;
            this.amount = payment.amount;
            this.paymentMethod = "QR Payment";
            this.paymentStatus = payment.paymentStatus;
        }
    }

    public void DisplayReceipt() {
        System.out.println("\n==========================================");
        System.out.println("             PAYMENT RECEIPT              ");
        System.out.println("==========================================");
        System.out.println("Payment ID     : " + paymentID);
        System.out.printf("Amount Paid    : RM %.2f%n", amount);
        System.out.println("Payment Method : " + paymentMethod);
        System.out.println("Payment Status : " + paymentStatus);
        System.out.println("==========================================");
    }
}
