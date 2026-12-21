/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hostellaundrymanagementsystem;

/**
 * CA23112
 */

//Protected class
public abstract class Machine {
    // Data
    protected String machineID;
    protected double pricePerCycle;
    protected MachineStatus status;
    
    //Constructor
    public Machine(String machineID, double pricePerCycle) {
        this.machineID = machineID;
        this.pricePerCycle = pricePerCycle;
        this.status = MachineStatus.AVAILABLE; // Default machine status
    }
    
    //Constructor overload (to handle specific status)
    public Machine(String machineID, double pricePerCycle, MachineStatus status) {
        this.machineID = machineID;
        this.pricePerCycle = pricePerCycle;
        this.status = status;
    }
    
    //Method getStatus
    public MachineStatus getStatus() {
        return this.status;
    }
    
    //Method updateStatus
    public void updateStatus(MachineStatus status) {
        this.status = status;
    }
    
    //Method isAvailable 
    public boolean isAvailable(String date, String time) {
        if (this.status == MachineStatus.UNDER_MAINTENANCE || this.status == MachineStatus.IN_USE) {
            return false;
        }
        // Check if machine is available
        return this.status == MachineStatus.AVAILABLE;
    }
    
    //Getters & setters for Admin/Booking/Payment class
    public String getMachineID() {
        return machineID;
    }

    public String getMachineId() {
        return machineID;
    }
    
    public double getPricePerCycle() {
        return pricePerCycle;
    }

    public void setPricePerCycle(double pricePerCycle) {
        this.pricePerCycle = pricePerCycle;
    }
    
    // to identify machine type without need to add "type" field
    public String getMachineType() {
        if (this instanceof WashingMachine) {
            return "Washing Machine";
        }
        if (this instanceof Dryer) {
            return "Dryer";
        }
        return "Machine";
    }
    
    //Abstract method to display extra machine details (capacity/duration)
    public abstract String getMachineDetails();

    @Override
    public String toString() {
        return "Machine ID: " + machineID +
               " | Price/Cycle: RM" + String.format("%.2f", pricePerCycle) +
               " | Status: " + status;
    }
}
