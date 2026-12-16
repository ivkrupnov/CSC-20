/*
 * ============================================================================
 *  Lab01.java  (package Main)  -  Integer Array Operations
 * ============================================================================
 *  WHAT IT DOES
 *    A class that WRAPS an int[] (field d) and offers: getSize, getElement,
 *    getMax, getSum and a static getStaticMin. The main() method is the
 *    professor's built-in auto-grader: it calls every method, including on
 *    an EMPTY array, and prints a grade out of 25.
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Lab01 - Integer Array Operations".
 *    2. Open src/Main/Lab01.java and click "Run" above main().
 *    Expected output:
 *        Grade: 25 / 25
 *        Comments: Great work!
 *
 *  HOW TO RUN IN A TERMINAL (package Main -> run from src/)
 *    cd "Lab01 - Integer Array Operations/src"
 *    javac Main/Lab01.java
 *    java Main.Lab01
 *
 *  DATA STRUCTURE : one-dimensional int array stored in a private field.
 *  BIG-O          : getSize O(1), getElement O(1),
 *                   getMax / getSum / getStaticMin O(n) (one pass each).
 *
 *  EDGE CASES (what the grader checks)
 *    empty array -> getElement returns -1, getMax returns -1,
 *                   getSum returns 0, getStaticMin returns -1
 *    (without these checks d[0] would throw ArrayIndexOutOfBoundsException)
 *
 *  TRACE getMax on a = {2,5,3,4,9,8,6,7,1,0}
 *    largest=2; i=1: 5>2 -> 5; i=2: 3 no; i=3: 4 no; i=4: 9>5 -> 9;
 *    the rest are smaller -> return 9
 *  TRACE getStaticMin on b = {5,4,6,3,7,2,8,-1,1,9}
 *    least=5 -> 4 -> 3 -> 2 -> -1 (index 7) -> return -1
 *  getSum(a) = 2+5+3+4+9+8+6+7+1+0 = 45
 * ============================================================================
 */
package Main;                                             // file lives in src/Main

public class Lab01{                                       // class name = file name
	// Copy this into each code file that is tested in place of their main method!
		public static void main(String[] args){              // entry point = the grader
				// TESTER: DO NOT MODIFY!!!
				String Feedback = ""; 	// This is for grading comments!
				int points = 25; 		// This is for points
				int[] c = new int[0];	// This is an empty array for testing
				int[] a = {2,5,3,4,9,8,6,7,1,0};           // test data: size 10, max 9, sum 45
				int[] b = {5,4,6,3,7,2,8,-1,1,9};          // test data for min: smallest is -1
				Lab01 lab = new Lab01(a);			// Declare and initialize class object
				// THIS IS THE GRADING PORTION!
				int size = lab.getSize();			// Retrieve tester size value (should be 10)
				if(size != 10){                            // wrong answer?
					points -= 5;                           // take off 5 points
					Feedback += "Inaccurate 'getSize' result. Should be 10 (-5 pts);"; // add a note
				}
				int element = lab.getElement(0);	// Retrieve tester element value (should be 2)
				if(element != 2){
					points -= 5;
					Feedback += "Inaccurate 'getElement' result. Should be 2 (-5 pts);";
				}
				int max = lab.getMax();				// Retrieve tester max value (should be 9)
				if(max != 9){
					points -= 5;
					Feedback += "Inaccurate 'getMax' result. Should be 9 (-5 pts);";
				}
				int sum = lab.getSum();				// Retrieve tester sum value (should be 45)
				if(sum != 45){
					points -= 5;
					Feedback += "Inaccurate 'getSum' result. Should be 45 (-5 pts);";
				}
				int min = Lab01.getStaticMin(b);	// Retrieve tester min value (should be -1)
				if(min != -1){
					points -= 5;
					Feedback += "Inaccurate 'getStaticMin' result. Should be -1 (-5 pts);";
				}
				// Check for OTHER deductions
				Lab01 lab1 = new Lab01(c);                 // second object wrapping the EMPTY array
				int elementEmpty = 0;
				try{                                       // try/catch: a crash also loses points
					elementEmpty = lab1.getElement(0);     // must return -1, not crash
					if(elementEmpty != -1){
						points -= 2;
						Feedback += "You are supposed to return -1 if array is empty in 'getElement' (-2 pts);";
					}
				}catch(ArrayIndexOutOfBoundsException ex){ // thrown if code did d[0] on an empty array
					points -= 2;
					Feedback += "You are supposed to return -1 if array is empty in 'getElement' (-2 pts);";
				}
				int maxEmpty = 0;
				try{
					maxEmpty = lab1.getMax();              // must return -1 for empty
					if(maxEmpty != -1){
						points -= 2;
						Feedback += "You are supposed to return -1 if array is empty in 'getMax' (-2 pts);";
					}
				}catch(ArrayIndexOutOfBoundsException ex){
					points -= 2;
					Feedback += "You are supposed to return -1 if array is empty in 'getMax' (-2 pts);";
				}


				int sumEmpty = lab1.getSum();              // must return 0 for empty
				if(sumEmpty != 0){
					points -= 2;
					Feedback += "You are supposed to return 0 if array is empty in 'getSum' (-2 pts);";
				}

				int minEmpty = 0;
				try{
					minEmpty = Lab01.getStaticMin(c);      // static call: ClassName.method(array)
					if(minEmpty != -1){
						points -= 2;
						Feedback += "You are supposed to return -1 if array is empty in 'getStaticMin' (-2 pts)";
					}
				}catch(ArrayIndexOutOfBoundsException ex){
					points -= 2;
					Feedback += "You are supposed to return -1 if array is empty in 'getStaticMin' (-2 pts)";
				}
				// FINAL GRADE AND COMMENTS
				if(points < 0)                             // never show a negative grade
					points = 0;
				if(points == 25)                           // perfect score
					Feedback = "Great work!";
				p("Grade: " + points + " / 25");           // print grade
				p("Comments: " + Feedback);                // print feedback
				// END OF TEST!!!
			}
	// HELPER METHOD FOR TEST: DO NOT MODIFY!!!
	// Generic method: <E> means it accepts ANY type and prints it.
	public static <E> void p(E item){
		System.out.println(item);
	}

	// Fields below here...
	private int[] d;                                      // the wrapped array (private = encapsulation)


	// Constructor below here...

	// Runs on "new Lab01(array)". Stores a REFERENCE to the caller's array (not a copy).
	public Lab01(int[] c) {

		this.d = c;                                       // field d now points to the same array as c
	}

	// Methods below here...

	// Returns how many elements the array holds. O(1).
	public int getSize() {
		return d.length;                                  // length is a field of every array
	}

	// Returns the element at 'index', or -1 if the array is empty. O(1).
	public int getElement(int index) {
		if (d.length > 0) {                               // array has at least one element
			return d[index];                              // direct index access
		} else {                                          // EDGE CASE: empty array
			return -1;                                    // sentinel value instead of crashing
		}
	}

	// Returns the largest value, or -1 if empty. One pass: O(n).
	public int getMax() {


		if (d.length == 0) {                              // EDGE CASE: empty array
			return -1;
		}

		int largest = d[0];                               // assume the first element is the largest

		for (int i = 1; i < d.length; i++) {              // start at 1 (index 0 already used)
			if (largest < d[i]) {                         // found something bigger?
				largest = d[i];                           // update the running max
			}
		}
		return largest;                                   // biggest value seen
	}

	// Returns the total of all elements, 0 if empty. O(n).
	public int getSum() {
		if (d.length == 0) {                              // EDGE CASE: empty -> sum is 0
			return 0;
		}

		int sum = 0;                                      // accumulator starts at 0

		for (int i = 0; i < d.length; i++) {              // visit every element
			sum = sum + d[i];                             // add it to the running total
		}
		return sum;
	}

	// STATIC: belongs to the class, not an object, so it takes the array as a
	// parameter and is called as Lab01.getStaticMin(b). Returns the smallest
	// value, or -1 if empty. O(n).
	public static int getStaticMin(int[] array) {
		if (array.length == 0) {                          // EDGE CASE: empty array
			return -1;
		}

		int least = array[0];                             // assume first is the smallest

		for(int i = 1; i < array.length; i++) {           // check the rest
			if (least > array[i]) {                       // found something smaller?
				least = array[i];                         // update the running min
			}
		}
		return least;
	}

}