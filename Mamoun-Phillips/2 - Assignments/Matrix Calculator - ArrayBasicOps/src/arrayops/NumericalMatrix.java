/*
 * NumericalMatrix - wraps an int[][] and returns a NEW matrix from add, subtract,
 * multiplyWise (cell by cell) and multiply (true matrix product). Returns null when the sizes
 * don't fit. Used by MatrixGUI; no main() here.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/2 - Assignments/Matrix Calculator - ArrayBasicOps"
 *   javac -d out src/arrayops/*.java
 *   java -cp out arrayops.MatrixGUI
 */

package arrayops;

public class NumericalMatrix {

	private int[][] numbers;                                      // numbers[row][col]

	public NumericalMatrix(int[][] numbers) {
		this.numbers = numbers;
	}

	// Element-by-element sum. Returns null if sizes differ or input is missing.
	public NumericalMatrix add(NumericalMatrix other) {

		if(other == null) {
			return null;
		}

		if(numbers == null || other.numbers == null) {
			return null;
		}

		if(numbers.length != other.numbers.length || numbers[0].length != other.numbers[0].length) {  // rows or columns differ
			return null;
		}

		int[][] sumArray = new int[numbers.length][numbers[0].length];  // result, same size


		for(int i = 0; i < numbers.length; i++) {
			for(int k = 0; k < numbers[0].length; k++) {
				sumArray[i][k] = numbers[i][k] + other.numbers[i][k];      // add matching cells
			}
		}

		return new NumericalMatrix(sumArray);
	}

	// Element-by-element difference (this - other).
	public NumericalMatrix subtract(NumericalMatrix other) {

		if(other == null) {                                          // same checks as add()
			return null;
		}

		if(numbers == null || other.numbers == null) {
			return null;
		}

		if(numbers.length != other.numbers.length || numbers[0].length != other.numbers[0].length) {
			return null;
		}

		int[][] subtractArray = new int[numbers.length][numbers[0].length];


		for(int i = 0; i < numbers.length; i++) {
			for(int k = 0; k < numbers[0].length; k++) {
				subtractArray[i][k] = numbers[i][k] - other.numbers[i][k];  // subtract matching cells
			}
		}

		return new NumericalMatrix(subtractArray);
	}

	// Element-by-element product (NOT the true matrix product).
	public NumericalMatrix multiplyWise(NumericalMatrix other) {

		if(other == null) {
			return null;
		}

		if(numbers == null || other.numbers == null) {
			return null;
		}

		if(numbers.length != other.numbers.length || numbers[0].length != other.numbers[0].length) {
			return null;
		}

		int[][] multipleWiseArray = new int[numbers.length][numbers[0].length];


		for(int i = 0; i < numbers.length; i++) {
			for(int k = 0; k < numbers[0].length; k++) {
				multipleWiseArray[i][k] = numbers[i][k] * other.numbers[i][k];  // multiply matching cells
			}
		}

		return new NumericalMatrix(multipleWiseArray);
	}

	// True matrix multiplication (rows of this x columns of other).
	public NumericalMatrix multiply(NumericalMatrix other) {

		if(other == null) {
			return null;
		}

		if(numbers == null || other.numbers == null) {
			return null;
		}

		if(numbers[0].length != other.numbers.length) {              // columns of A must equal rows of B
			return null;
		}

		int[][] multiplyArray = new int[numbers.length][other.numbers[0].length];  // rows of A x columns of B

		for (int i = 0; i < numbers.length; i++) { //rows of matrix 1
	        for (int j = 0; j < other.numbers[0].length; j++) { //columns of matrix 2
	            for (int k = 0; k < numbers[0].length; k++) {     // across row i of A, down column j of B

	            	multiplyArray[i][j] += numbers[i][k] * other.numbers[k][j];  // dot product, added up
	            }
	        }
		}

		return new NumericalMatrix(multiplyArray);
	}


	// One row per line, values separated by spaces.
	@Override
	public String toString() {
		String result = "";

		for(int i = 0; i < numbers.length; i++) {
			for(int k = 0; k < numbers[i].length; k++) {
				result += numbers[i][k] + " ";
			}
			result += "\n";
		}
		return result;
	}
}
