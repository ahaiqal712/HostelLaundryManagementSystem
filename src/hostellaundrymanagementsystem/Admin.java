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

public class Admin extends User {

    // Attribute
    private String adminId;

    // Constructor
    public Admin(String fullName, String userId, String userPhoneNum,
                 String password, String adminId) {

        super(fullName, userId, userPhoneNum, password);
        this.adminId = adminId;
    }

    // Getter and Setter
    public String getAdminId() {
        return adminId;
    }

    public void setAdminId(String adminId) {
        this.adminId = adminId;
    }
    
    //Convert String input to MachineStatus
    private MachineStatus parseMachineStatus(String status) {
        if (status == null) {
            return null;
        }
        switch (status.trim().toLowerCase()) {
            case "available":
                return MachineStatus.AVAILABLE;
            case "booked":
            case "reserved":
                return MachineStatus.RESERVED;
            case "in use":
            case "in_use":
                return MachineStatus.IN_USE;
            case "maintenance":
            case "under maintenance":
            case "under_maintenance":
                return MachineStatus.UNDER_MAINTENANCE;
            default:
                return null;
        }
    }

    // Add Machine
    public Machine addMachine(Machine machine, List<Machine> machineList) {

        if (machine != null && machineList != null) {

            machineList.add(machine);
            System.out.println("Machine added successfully.");
            System.out.println(machine);

            return machine;
        }

        System.out.println("Unable to add machine.");
        return null;
    }

    // Update Machine Type via machine factory
    public Machine updateMachine(Machine machine, String newType, List<Machine> machineList) {

        if (machine != null && newType != null && !newType.trim().isEmpty()) {
            try {
                String newId = MachineFactory.generateNextMachineId(newType, machineList);
                Machine updated = MachineFactory.createMachine(
                    newType,
                    newId,
                    machine.getPricePerCycle(),
                    8.0,
                    newType.trim().equalsIgnoreCase("dryer") ? 40 : 45
                );
                updated.updateStatus(machine.getStatus());

                if (machineList != null) {
                    int idx = machineList.indexOf(machine);
                    if (idx != -1) {
                        machineList.set(idx, updated);
                    }
                }

                System.out.println("Machine updated successfully.");
                System.out.println(updated);
                return updated;
            } catch (IllegalArgumentException ex) {
                System.out.println("Unable to update machine: " + ex.getMessage());
                return null;
            }
        }

        System.out.println("Unable to update machine.");
        return null;
    }
    
    // If called without list
    public void updateMachine(Machine machine, String newType) {
        updateMachine(machine, newType, null);
    }
    
    // Update Machine Status
    public void updateMachineStatus(Machine machine, String status) {

        MachineStatus mappedStatus = parseMachineStatus(status);

        if (machine != null && mappedStatus != null) {

            machine.updateStatus(mappedStatus);

            System.out.println("Machine " + machine.getMachineID()
                               + " status changed to: " + mappedStatus);

        } 
        
        else {
            System.out.println("Unable to update machine status.");
        }
    }

    // View Booking
    public Booking viewBooking(List<Booking> bookings) {

        System.out.println("\n--- All Student Bookings ---");

        if (bookings == null || bookings.isEmpty()) {
            System.out.println("No bookings recorded yet.");
            return null;
        }

        for (Booking booking : bookings) {
            System.out.println(booking.getBookingDetails());
        }

        return bookings.get(bookings.size() - 1);
    }

    // Check Payment
    public Payment checkPayment(List<Payment> payments) {

        System.out.println("\n--- Payment Records ---");

        if (payments == null || payments.isEmpty()) {
            System.out.println("No payments recorded yet.");
            return null;
        }

        for (Payment payment : payments) {
            System.out.println(payment.getPaymentDetails());
        }

        return payments.get(payments.size() - 1);
    }

    // Display Admin Details
    @Override
    public String getUserDetails() {

        return super.getUserDetails() + " | Admin ID: " + adminId;
    }
}


