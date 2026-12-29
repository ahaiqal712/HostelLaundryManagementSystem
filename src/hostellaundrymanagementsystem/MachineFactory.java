package hostellaundrymanagementsystem;

import java.util.List;

/**
 * CA23112 MUHAMMAD ALIF HAIQAL BIN ZAINUDDIN
 */

public class MachineFactory {

    public static String getMachineIdPrefix(String type) {
        if (type != null && type.trim().equalsIgnoreCase("Dryer")) {
            return "D";
        }
        return "W";
    }

    public static String generateNextMachineId(String type, List<Machine> machines) {
        String prefix = getMachineIdPrefix(type);
        int next = 1;

        if (machines != null) {
            for (Machine machine : machines) {
                if (machine == null || machine.getMachineID() == null) {
                    continue;
                }

                String id = machine.getMachineID().trim().toUpperCase();
                if (!id.startsWith(prefix)) {
                    continue;
                }

                String digits = id.substring(prefix.length()).replaceAll("\\D+", "");
                if (!digits.isEmpty()) {
                    try {
                        next = Math.max(next, Integer.parseInt(digits) + 1);
                    } catch (NumberFormatException ignored) {
                    }
                }
            }
        }

        String candidate;
        do {
            candidate = String.format(prefix + "%02d", next++);
        } while (machineIdExists(candidate, machines));

        return candidate;
    }

    private static boolean machineIdExists(String candidate, List<Machine> machines) {
        if (machines == null) {
            return false;
        }

        for (Machine machine : machines) {
            if (machine != null && machine.getMachineID() != null
                    && machine.getMachineID().equalsIgnoreCase(candidate)) {
                return true;
            }
        }
        return false;
    }

    public static Machine createMachineByVariant(String type, String machineID,
                                                  String variantCode) {
        if (type == null || variantCode == null) {
            throw new IllegalArgumentException("Type and variant cannot be null.");
        }

        String normalizedType = type.trim().toLowerCase();
        String normalizedVariant = variantCode.trim().toUpperCase();

        if (normalizedType.equals("washer")
                || normalizedType.equals("washingmachine")
                || normalizedType.equals("washing machine")) {
            switch (normalizedVariant) {
                case "8KG":
                    return new WashingMachine(machineID, 5.00, 8.0, 45);
                case "12KG":
                    return new WashingMachine(machineID, 7.50, 12.0, 55);
                case "16KG":
                    return new WashingMachine(machineID, 10.00, 16.0, 65);
                default:
                    throw new IllegalArgumentException("Unsupported washer variant: " + variantCode);
            }
        }

        if (normalizedType.equals("dryer")) {
            switch (normalizedVariant) {
                case "8KG":
                    return new Dryer(machineID, 4.00, 8.0, 40);
                case "12KG":
                    return new Dryer(machineID, 6.00, 12.0, 50);
                case "16KG":
                    return new Dryer(machineID, 8.00, 16.0, 60);
                default:
                    throw new IllegalArgumentException("Unsupported dryer variant: " + variantCode);
            }
        }

        throw new IllegalArgumentException("Unknown machine type: " + type);
    }

    public static Machine createMachine(String type, String machineID,
                                        double pricePerCycle, double capacityKg,
                                        int durationMinutes) {
        if (type == null || machineID == null || machineID.trim().isEmpty()) {
            throw new IllegalArgumentException("Type and Machine ID cannot be empty.");
        }
        if (pricePerCycle <= 0 || capacityKg <= 0 || durationMinutes <= 0) {
            throw new IllegalArgumentException("Price, capacity, and duration must be greater than 0.");
        }

        String normalizedType = type.trim().toLowerCase();
        if (normalizedType.equals("washer")
                || normalizedType.equals("washingmachine")
                || normalizedType.equals("washing machine")) {
            return new WashingMachine(machineID.trim(), pricePerCycle, capacityKg, durationMinutes);
        }
        if (normalizedType.equals("dryer")) {
            return new Dryer(machineID.trim(), pricePerCycle, capacityKg, durationMinutes);
        }

        throw new IllegalArgumentException("Unknown machine type: " + type);
    }

}