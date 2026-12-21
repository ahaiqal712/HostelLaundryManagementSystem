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

public class Dryer extends Machine {
    private double capacity;     // in kg
    private int dryDuration;     // in minute

    // Constructor with default status (available)
    public Dryer(String machineID, double pricePerCycle, double capacity, int dryDuration) {
        super(machineID, pricePerCycle);
        this.capacity = capacity;
        this.dryDuration = dryDuration;
    }

    // Constructor overload with explicit status
    public Dryer(String machineID, double pricePerCycle, MachineStatus status,
                 double capacity, int dryDuration) {
        super(machineID, pricePerCycle, status);
        this.capacity = capacity;
        this.dryDuration = dryDuration;
    }
    
    // Getter setter
    public double getCapacity() {
        return capacity;
    }

    public void setCapacity(double capacity) {
        this.capacity = capacity;
    }

    public int getDryDuration() {
        return dryDuration;
    }

    public void setDryDuration(int dryDuration) {
        this.dryDuration = dryDuration;
    }

    @Override
    public String getMachineDetails() {
        return "Dryer [" + machineID + "] - Capacity: " + capacity +
               " kg | Dry Duration: " + dryDuration + " mins | Price: RM" +
               String.format("%.2f", pricePerCycle) + " | Status: " + status;
    }

    @Override
    public String toString() {
        return getMachineDetails();
    }
}
