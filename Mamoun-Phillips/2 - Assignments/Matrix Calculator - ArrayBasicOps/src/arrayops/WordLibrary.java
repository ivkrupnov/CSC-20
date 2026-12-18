/*
 * WordLibrary - a lookup table of word pairs, e.g. ("Water", "Fire") -> "Steam", stored in a Map.
 * combine(a, b) ignores order and capital letters and falls back to a + b for unknown pairs.
 * Used by StringMatrix and MatrixGUI; no main() here.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Matrix Calculator - ArrayBasicOps"
 *   javac -d out src/arrayops/*.java
 *   java -cp out arrayops.MatrixGUI
 */

package arrayops;

import java.util.LinkedHashMap;                                // a HashMap that keeps the insertion order
import java.util.Map;

public class WordLibrary {

    private static final Map<String, String> library = new LinkedHashMap<>();  // one shared map for the whole program

    static {                                                   // static block: runs once, when the class is first used
        // Vehicles
        addCombination("Bicycle", "Engine", "Motorcycle");
        addCombination("House", "Wheels", "Camper");
        addCombination("Car", "Electricity", "Electric Car");
        addCombination("Camera", "Drone", "Flying Camera");

        // Science
        addCombination("Water", "Fire", "Steam");
        addCombination("Sand", "Heat", "Glass");
        addCombination("Iron", "Carbon", "Steel");
        addCombination("Copper", "Tin", "Bronze");
        addCombination("Water", "Cold", "Ice");
        addCombination("Ice", "Heat", "Water");
        addCombination("Earth", "Water", "Mud");

        // Food
        addCombination("Flour", "Water", "Dough");
        addCombination("Dough", "Oven", "Bread");
        addCombination("Milk", "Bacteria", "Yogurt");

        // Nature
        addCombination("Sun", "Rain", "Rainbow");
        addCombination("Ocean", "Wind", "Waves");
        addCombination("Wood", "Fire", "Ash");
        addCombination("Clay", "Fire", "Pottery");

        // Fantasy
        addCombination("Horse", "Wings", "Pegasus");
        addCombination("Human", "Machine", "Cyborg");
        addCombination("Human", "Fish", "Mermaid");
        addCombination("Dragon", "Ice", "Ice Dragon");

        // Objects
        addCombination("Paper", "Ink", "Book");
        addCombination("Wood", "Wheels", "Cart");
        addCombination("Stone", "Hammer", "Gravel");
    }

    // Create a unique key for two words
    // Same key for (a, b) and (b, a): lowercase both and put the smaller first.
    private static String key(String first, String second) {

        String a = first.trim().toLowerCase();
        String b = second.trim().toLowerCase();

        // Allow combinations in either order
        if (a.compareTo(b) <= 0) {                             // is a alphabetically first?
            return a + "|" + b;
        }

        return b + "|" + a;                                    // put the smaller word first
    }

    // Add a new combination
    // Throws IllegalArgumentException for a null or blank word.
    public static void addCombination(
            String first, String second, String result) {

        if (first == null || second == null || result == null ||
            first.trim().isEmpty() ||
            second.trim().isEmpty() ||
            result.trim().isEmpty()) {

            throw new IllegalArgumentException(
                "All three fields must contain text."
            );
        }

        library.put(key(first, second), result.trim());
    }

    // Find a matching combination
    // Returns the stored result, or the two words joined.
    public static String combine(String first, String second) {

        String result = library.get(key(first, second));       // O(1) average; null if missing

        if (result != null) {
            return result;
        }

        return first + second;                                 // unknown pair: just join them
    }

    // Return all combinations for display
    // One line per pair: "fire + water = Steam".
    public static String getAllCombinations() {

        StringBuilder output = new StringBuilder();

        for (Map.Entry<String, String> entry : library.entrySet()) {

            String[] words = entry.getKey().split("\\|");      // "fire|water" -> two words (| must be escaped in a regex)

            output.append(words[0])
                  .append(" + ")
                  .append(words[1])
                  .append(" = ")
                  .append(entry.getValue())
                  .append("\n");
        }

        return output.toString();
    }
}