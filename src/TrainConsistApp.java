import java.util.*;

// ---------------------- Train Consist Management App ----------------------
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- LinkedHashSet for Train Formation ----------------
        Set<String> trainFormation = new LinkedHashSet<>();

        // ---------------- Attach Bogies ----------------
        trainFormation.add("Engine");
        trainFormation.add("Sleeper");
        trainFormation.add("Cargo");
        trainFormation.add("Guard");

        // ---------------- Attempt Duplicate ----------------
        trainFormation.add("Sleeper"); // Duplicate (ignored)

        System.out.println("\nFinal Train Formation (Insertion Order Preserved):");
        System.out.println(trainFormation);

        System.out.println("\nProgram continues...");
    }
}