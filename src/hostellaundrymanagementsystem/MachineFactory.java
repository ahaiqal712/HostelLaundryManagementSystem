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

public class MachineFactory {

    // Default spec for new machines
    private static final double DEFAULT_WASHER_PRICE = 5.00;
    private static final double DEFAULT_WASHER_CAPACITY = 8.0;
    private static final int    DEFAULT_WASHER_DURATION = 45;

    private static final double DEFAULT_DRYER_PRICE = 4.00;
    private static final double DEFAULT_DRYER_CAPACITY = 8.0;
    private static final int    DEFAULT_DRYER_DURATION = 40;

    // Method createMachine
    public static Machine createMachine(String type, String id) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Machine type cannot be null or empty.");
        }
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Machine ID cannot be null or empty.");
        }

        String normalizedType = type.trim().toLowerCase();

        switch (normalizedType) {
            case "washingmachine":
            case "washing machine":
            case "washer":
            case "wm":
                return new WashingMachine(
                    id.trim(),
                    DEFAULT_WASHER_PRICE,
                    DEFAULT_WASHER_CAPACITY,
                    DEFAULT_WASHER_DURATION
                );

            case "dryer":
            case "dr":
                return new Dryer(
                    id.trim(),
                    DEFAULT_DRYER_PRICE,
                    DEFAULT_DRYER_CAPACITY,
                    DEFAULT_DRYER_DURATION
                );

            default:
                throw new IllegalArgumentException("Unknown machine type: " + type);
        }
    }

    // Overload helper if admin want to custom price, capacity, and duration
    public static Machine createMachine(String type, String id, double pricePerCycle,
                                        double capacity, int duration) {
        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Machine type cannot be null or empty.");
        }
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Machine ID cannot be null or empty.");
        }

        String normalizedType = type.trim().toLowerCase();

        switch (normalizedType) {
            case "washingmachine":
            case "washing machine":
            case "washer":
            case "wm":
            
            return new WashingMachine(id.trim(), pricePerCycle, capacity, duration);

            case "dryer":
            case "dr":
            
            return new Dryer(id.trim(), pricePerCycle, capacity, duration);

            default:
            throw new IllegalArgumentException("Unknown machine type: " + type);
        }
    }
}