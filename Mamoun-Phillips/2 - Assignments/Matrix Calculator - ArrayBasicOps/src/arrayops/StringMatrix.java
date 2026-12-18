/*
 * StringMatrix - a grid of words. add() combines matching cells with WordLibrary,
 * e.g. "Water" + "Fire" -> "Steam"; unknown pairs are just joined ("Cat" + "Dog" -> "CatDog").
 * Used by MatrixGUI; no main() here.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Matrix Calculator - ArrayBasicOps"
 *   javac -d out src/arrayops/*.java
 *   java -cp out arrayops.MatrixGUI
 */

package arrayops;

public class StringMatrix {

	private String[][] words;                                     // words[row][col]

	public StringMatrix(String[][] words) {
		this.words = words;
	}

	// Combine matching cells. Returns null if sizes differ or input is missing.
	public StringMatrix add(StringMatrix other) {

		if(other == null) {
			return null;
		}

		if(words == null || other.words == null) {
			return null;
		}

		if(words.length != other.words.length || words[0].length != other.words[0].length) {  // sizes differ
			return null;
		}

		String[][] wordsArray = new String[words.length][words[0].length];

		for (int i = 0; i < words.length; i++) {
		    for (int k = 0; k < words[i].length; k++) {

		    	wordsArray[i][k] = WordLibrary.combine(                 // look the pair up in the library
		    		    words[i][k],
		    		    other.words[i][k]
		    		);

		    }
		}

		return new StringMatrix(wordsArray);

	}


	// One row per line, words separated by 4 spaces.
	@Override
	public String toString() {

	    String result = "";

	    for (int i = 0; i < words.length; i++) {
	        for (int k = 0; k < words[i].length; k++) {

	            result += words[i][k] + "    ";
	        }

	        result += "\n";
	    }

	    return result;
	}

}
