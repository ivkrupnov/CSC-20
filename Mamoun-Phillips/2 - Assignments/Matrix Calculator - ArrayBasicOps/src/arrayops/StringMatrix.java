/*
 * ============================================================================
 *  StringMatrix.java  (package arrayops)  -  2-D array of words, "added"
 * ============================================================================
 *  WHAT IT DOES
 *    Wraps a String[][] (a grid of words). add(other) combines matching cells
 *    with WordLibrary.combine(), e.g. "Water" + "Fire" -> "Steam". Unknown
 *    pairs are simply joined: "Cat" + "Dog" -> "CatDog".
 *    Used by MatrixGUI.java (run that file; this class has no main()).
 *
 *  EXAMPLE
 *    A = | Water  Sand |    B = | Fire  Heat |   ->  A.add(B) = | Steam  Glass |
 *
 *  BIG-O : add O(rows * cols) lookups; each HashMap lookup is O(1) on average.
 *          toString O(rows * cols).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/2 - Assignments/Matrix Calculator - ArrayBasicOps"
 *    javac -d out src/arrayops/*.java
 *    java -cp out arrayops.MatrixGUI
 * ============================================================================
 */
package arrayops;                                         // file is in src/arrayops

public class StringMatrix {

	private String[][] words;                             // the grid of words, words[row][col]

	// Constructor: keeps a reference to the given 2-D array.
	public StringMatrix(String[][] words) {
		this.words = words;
	}

	// Combine matching cells. Returns null if sizes differ or input is missing.
	public StringMatrix add(StringMatrix other) {

		if(other == null) {                               // no second matrix
			return null;
		}

		if(words == null || other.words == null) {        // missing array
			return null;
		}

		if(words.length != other.words.length || words[0].length != other.words[0].length) { // sizes differ
			return null;
		}

		String[][] wordsArray = new String[words.length][words[0].length]; // result grid (starts as nulls)

		for (int i = 0; i < words.length; i++) {          // each row
		    for (int k = 0; k < words[i].length; k++) {   // each column

		    	wordsArray[i][k] = WordLibrary.combine(   // static call: look up the pair in the library
		    		    words[i][k],                      // word from this matrix
		    		    other.words[i][k]                 // matching word from the other matrix
		    		);

		    }
		}

		return new StringMatrix(wordsArray);              // new object holding the results

	}


	// One row per line, words separated by 4 spaces.
	@Override
	public String toString() {

	    String result = "";

	    for (int i = 0; i < words.length; i++) {          // each row
	        for (int k = 0; k < words[i].length; k++) {   // each word

	            result += words[i][k] + "    ";
	        }

	        result += "\n";                               // end of row
	    }

	    return result;
	}

}
