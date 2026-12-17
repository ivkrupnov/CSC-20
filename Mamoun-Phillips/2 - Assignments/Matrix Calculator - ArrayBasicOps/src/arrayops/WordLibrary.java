/*
 * ============================================================================
 *  WordLibrary.java  (package arrayops)  -  lookup table of word combinations
 * ============================================================================
 *  WHAT IT DOES
 *    Stores pairs like ("Water", "Fire") -> "Steam" in a Map. combine(a, b)
 *    returns the stored result, or just a + b when the pair is unknown.
 *    The order of the two words does not matter and case is ignored:
 *    combine("fire", "WATER") also gives "Steam".
 *    Used by StringMatrix.add() and MatrixGUI (no main() here).
 *
 *  DATA STRUCTURE : LinkedHashMap<String, String>
 *    key   = "word1|word2" (both lowercase, sorted alphabetically)
 *    value = the result word
 *    A HashMap gives O(1) average lookup; LINKED keeps insertion order so
 *    getAllCombinations() lists them in the order they were added.
 *
 *  TRACE combine("Water", "Fire")
 *    key("Water","Fire") -> a="water", b="fire"; "water" > "fire" -> "fire|water"
 *    library.get("fire|water") -> "Steam"
 *
 *  NOTE: putting the same pair twice overwrites the old result (Map keys
 *        are unique).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/2 - Assignments/Matrix Calculator - ArrayBasicOps"
 *    javac -d out src/arrayops/*.java
 *    java -cp out arrayops.MatrixGUI
 * ============================================================================
 */
package arrayops;                                         // file is in src/arrayops

import java.util.LinkedHashMap;                           // hash map that remembers insertion order
import java.util.Map;                                     // Map interface

public class WordLibrary {

    private static final Map<String, String> library = new LinkedHashMap<>(); // ONE shared map for the whole program

    static {                                              // STATIC INITIALIZER: runs once when the class is first used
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
    // Same key for (a, b) and (b, a): lowercase both, put the smaller first.
    private static String key(String first, String second) {

        String a = first.trim().toLowerCase();            // remove spaces, ignore case
        String b = second.trim().toLowerCase();

        // Allow combinations in either order
        if (a.compareTo(b) <= 0) {                        // compareTo < 0 means a comes first alphabetically
            return a + "|" + b;
        }

        return b + "|" + a;                               // swap so the smaller word is first
    }

    // Add a new combination
    // Throws IllegalArgumentException if any word is null or blank.
    public static void addCombination(
            String first, String second, String result) {

        if (first == null || second == null || result == null ||  // missing value?
            first.trim().isEmpty() ||                              // or only spaces?
            second.trim().isEmpty() ||
            result.trim().isEmpty()) {

            throw new IllegalArgumentException(           // stop with an error message
                "All three fields must contain text."
            );
        }

        library.put(key(first, second), result.trim());   // store (or overwrite) the pair
    }

    // Find a matching combination
    // Returns the stored result, or the two words joined if the pair is unknown.
    public static String combine(String first, String second) {

        String result = library.get(key(first, second));  // O(1) average lookup; null if missing

        if (result != null) {                             // pair is in the library
            return result;
        }

        return first + second;                            // fallback: simple concatenation
    }

    // Return all combinations for display
    // One line per pair: "fire + water = Steam".
    public static String getAllCombinations() {

        StringBuilder output = new StringBuilder();       // efficient way to build a long String

        for (Map.Entry<String, String> entry : library.entrySet()) { // each key/value pair, in insertion order

            String[] words = entry.getKey().split("\\|");  // split "fire|water" at '|' (escaped: | is special in regex)

            output.append(words[0])                       // first word
                  .append(" + ")
                  .append(words[1])                       // second word
                  .append(" = ")
                  .append(entry.getValue())               // result
                  .append("\n");
        }

        return output.toString();                         // convert the builder to a String
    }
}