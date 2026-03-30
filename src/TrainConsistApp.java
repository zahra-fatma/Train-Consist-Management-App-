import java.util.*;

// ---------------------- Train Consist Management App ----------------------
public class TrainConsistApp {

    public static void main(String[] args) {

        System.out.println("=== Train Consist Management App ===");

        // ---------------- HashSet for Unique Bogie IDs ----------------
        Set<String> bogieIDs = new HashSet<>();

        // ---------------- Add Bogie IDs (with duplicates) ----------------
        bogieIDs.add("BG101");
        bogieIDs.add("BG102");
        bogieIDs.add("BG103");
        bogieIDs.add("BG101"); // Duplicate
        bogieIDs.add("BG102"); // Duplicate

        // ---------------- Display Result ----------------
        System.out.println("\nBogie IDs after insertion (duplicates ignored):");
        System.out.println(bogieIDs);

        System.out.println("\nTotal unique bogies: " + bogieIDs.size());

        System.out.println("\nProgram continues...");
    }
}