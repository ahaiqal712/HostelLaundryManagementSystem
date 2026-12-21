/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hostellaundrymanagementsystem;

/**
 * GROUP PROJECT
 * CA23112
 * MUHAMMAD ALIF HAIQAL BIN ZAINUDDIN
 */

public class WashingMachine extends Machine {
    private double capacity;      //in kg
    private int washDuration;     //in minute

    // Constructor with default status (available)
    public WashingMachine(String machineID, double pricePerCycle, double capacity, int washDuration) {
        super(machineID, pricePerCycle);
        this.capacity = capacity;
        this.washDuration = washDuration;
    }

    // Constructor overload with explicit status
    public WashingMachine(String machineID, double pricePerCycle, MachineStatus status, double capacity, int washDuration) {
        super(machineID, pricePerCycle, status);
        this.capacity = capacity;
        this.washDuration = washDuration;
    }

    //Getter setter
    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public int getWashDuration() {
        return washDuration;
    }

    public void setWashDuration(int washDuration) {
        this.washDuration = washDuration;
    }

    @Override
    public String getMachineDetails() {
        return "Washing Machine [" + machineID + "] - Capacity: " + capacity + " kg | Wash Duration: " + washDuration + " mins | Price: RM" + String.format("%.2f", pricePerCycle) + " | Status: " + status;
    }

    @Override
    public String toString() {
        return getMachineDetails();
    }
}
