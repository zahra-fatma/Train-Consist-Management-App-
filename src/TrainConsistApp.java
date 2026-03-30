import java.util.*;

// ---------------------- Train Consist Management App ----------------------
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- HashMap for Bogie → Capacity ----------------
        Map<String, Integer> bogieCapacity = new HashMap<>();

        // ---------------- Insert Bogie Capacities ----------------
        bogieCapacity.put("Sleeper", 72);
        bogieCapacity.put("AC Chair", 48);
        bogieCapacity.put("First Class", 36);
        bogieCapacity.put("Cargo", 1000); // load capacity (kg)

        System.out.println("\nBogie Capacity Details:");

        // ---------------- Iterate using entrySet() ----------------
        for (Map.Entry<String, Integer> entry : bogieCapacity.entrySet()) {
            System.out.println("Bogie: " + entry.getKey() +
                    " → Capacity: " + entry.getValue());
        }

        System.out.println("\nProgram continues...");
    }
}