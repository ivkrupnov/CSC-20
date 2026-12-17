/*
 * ============================================================================
 *  NumericalMatrix.java  (package arrayops)  -  2-D int matrix operations
 * ============================================================================
 *  WHAT IT DOES
 *    Wraps an int[][] and provides four operations. Each one returns a NEW
 *    NumericalMatrix (the originals are not changed), or null if the input
 *    is missing or the sizes do not fit.
 *      add          : C[i][k] = A[i][k] + B[i][k]        (same size needed)
 *      subtract     : C[i][k] = A[i][k] - B[i][k]        (same size needed)
 *      multiplyWise : C[i][k] = A[i][k] * B[i][k]        (same size needed)
 *                     (element-wise / "Hadamard" product)
 *      multiply     : C[i][j] = sum over k of A[i][k] * B[k][j]
 *                     (true matrix product: A's COLUMNS must equal B's ROWS;
 *                      result is A.rows x B.cols)
 *    Used by MatrixGUI.java (run that file; this class has no main()).
 *
 *  BIG-O (n x n matrices)
 *    add / subtract / multiplyWise : O(n^2)  (two nested loops)
 *    multiply                      : O(n^3)  (three nested loops)
 *    toString                      : O(n^2)
 *
 *  TRACE multiply, 2x2:
 *    A = |1 2|   B = |5 6|
 *        |3 4|       |7 8|
 *    C[0][0] = 1*5 + 2*7 = 19     C[0][1] = 1*6 + 2*8 = 22
 *    C[1][0] = 3*5 + 4*7 = 43     C[1][1] = 3*6 + 4*8 = 50
 *
 *  NOTE: the size checks use numbers[0].length, so an array with 0 rows
 *        would throw ArrayIndexOutOfBoundsException (edge case not handled).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/2 - Assignments/Matrix Calculator - ArrayBasicOps"
 *    javac -d out src/arrayops/*.java
 *    java -cp out arrayops.MatrixGUI
 * ============================================================================
 */
package arrayops;                                         // file is in src/arrayops

public class NumericalMatrix {

	private int[][] numbers;                              // the matrix data, numbers[row][col]

	// Constructor: keeps a reference to the given 2-D array.
	public NumericalMatrix(int[][] numbers) {
		this.numbers = numbers;                           // field = parameter
	}

	// Element-by-element sum. Returns null if sizes differ or input is missing.
	public NumericalMatrix add(NumericalMatrix other) {

		if(other == null) {                               // no second matrix object
			return null;
		}

		if(numbers == null || other.numbers == null) {    // one of the arrays is missing
			return null;
		}

		if(numbers.length != other.numbers.length || numbers[0].length != other.numbers[0].length) { // rows or cols differ
			return null;
		}

		int[][] sumArray = new int[numbers.length][numbers[0].length]; // result array, same size (filled with 0s)


		for(int i = 0; i < numbers.length; i++) {         // each row
			for(int k = 0; k < numbers[0].length; k++) {  // each column
				sumArray[i][k] = numbers[i][k] + other.numbers[i][k]; // add matching cells
			}
		}

		return new NumericalMatrix(sumArray);             // wrap the result in a new object
	}

	// Element-by-element difference (this - other).
	public NumericalMatrix subtract(NumericalMatrix other) {

		if(other == null) {                               // same three validity checks as add()
			return null;
		}

		if(numbers == null || other.numbers == null) {
			return null;
		}

		if(numbers.length != other.numbers.length || numbers[0].length != other.numbers[0].length) {
			return null;
		}

		int[][] subtractArray = new int[numbers.length][numbers[0].length]; // result array


		for(int i = 0; i < numbers.length; i++) {         // each row
			for(int k = 0; k < numbers[0].length; k++) {  // each column
				subtractArray[i][k] = numbers[i][k] - other.numbers[i][k]; // subtract matching cells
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

		int[][] multipleWiseArray = new int[numbers.length][numbers[0].length]; // result array


		for(int i = 0; i < numbers.length; i++) {
			for(int k = 0; k < numbers[0].length; k++) {
				multipleWiseArray[i][k] = numbers[i][k] * other.numbers[i][k]; // multiply matching cells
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

		if(numbers[0].length != other.numbers.length) {   // RULE: columns of A must equal rows of B
			return null;
		}

		int[][] multiplyArray = new int[numbers.length][other.numbers[0].length]; // result: A.rows x B.cols

		for (int i = 0; i < numbers.length; i++) { //rows of matrix 1
	        for (int j = 0; j < other.numbers[0].length; j++) { //columns of matrix 2
	            for (int k = 0; k < numbers[0].length; k++) {  // walk across row i of A and down column j of B

	            	multiplyArray[i][j] += numbers[i][k] * other.numbers[k][j]; // dot product, accumulated
	            }
	        }
		}

		return new NumericalMatrix(multiplyArray);
	}


	// One row per line, values separated by spaces.
	@Override
	public String toString() {
		String result = "";                               // build the text here

		for(int i = 0; i < numbers.length; i++) {         // each row
			for(int k = 0; k < numbers[i].length; k++) {  // each value in the row
				result += numbers[i][k] + " ";
			}
			result += "\n";                               // end of row
		}
		return result;
	}
}
