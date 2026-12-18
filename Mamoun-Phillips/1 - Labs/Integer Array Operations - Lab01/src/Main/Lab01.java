/*
 * Lab01 - Integer Array Operations
 * A class that wraps an int[] and returns its size, one element, the max, the sum and the min.
 * main() is the professor's auto-grader: it tests every method, also on an empty array,
 * and prints a grade out of 25. Empty arrays return -1 (or 0 for the sum) instead of crashing.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/Integer Array Operations - Lab01"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.Lab01
 */

package Main;

public class Lab01{
	// Copy this into each code file that is tested in place of their main method!
		public static void main(String[] args){
				// TESTER: DO NOT MODIFY!!!
				String Feedback = ""; 	// This is for grading comments!
				int points = 25; 		// This is for points
				int[] c = new int[0];	// This is an empty array for testing
				int[] a = {2,5,3,4,9,8,6,7,1,0};           // test data: size 10, max 9, sum 45
				int[] b = {5,4,6,3,7,2,8,-1,1,9};                          // smallest is -1
				Lab01 lab = new Lab01(a);			// Declare and initialize class object
				// THIS IS THE GRADING PORTION!
				int size = lab.getSize();			// Retrieve tester size value (should be 10)
				if(size != 10){
					points -= 5;
					Feedback += "Inaccurate 'getSize' result. Should be 10 (-5 pts);";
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
				Lab01 lab1 = new Lab01(c);                                 // same tests on an empty array
				int elementEmpty = 0;
				try{                                       // try/catch: a crash also loses points
					elementEmpty = lab1.getElement(0);
					if(elementEmpty != -1){
						points -= 2;
						Feedback += "You are supposed to return -1 if array is empty in 'getElement' (-2 pts);";
					}
				}catch(ArrayIndexOutOfBoundsException ex){                 // thrown by d[0] on an empty array
					points -= 2;
					Feedback += "You are supposed to return -1 if array is empty in 'getElement' (-2 pts);";
				}
				int maxEmpty = 0;
				try{
					maxEmpty = lab1.getMax();
					if(maxEmpty != -1){
						points -= 2;
						Feedback += "You are supposed to return -1 if array is empty in 'getMax' (-2 pts);";
					}
				}catch(ArrayIndexOutOfBoundsException ex){
					points -= 2;
					Feedback += "You are supposed to return -1 if array is empty in 'getMax' (-2 pts);";
				}


				int sumEmpty = lab1.getSum();
				if(sumEmpty != 0){
					points -= 2;
					Feedback += "You are supposed to return 0 if array is empty in 'getSum' (-2 pts);";
				}

				int minEmpty = 0;
				try{
					minEmpty = Lab01.getStaticMin(c);
					if(minEmpty != -1){
						points -= 2;
						Feedback += "You are supposed to return -1 if array is empty in 'getStaticMin' (-2 pts)";
					}
				}catch(ArrayIndexOutOfBoundsException ex){
					points -= 2;
					Feedback += "You are supposed to return -1 if array is empty in 'getStaticMin' (-2 pts)";
				}
				// FINAL GRADE AND COMMENTS
				if(points < 0)
					points = 0;
				if(points == 25)
					Feedback = "Great work!";
				p("Grade: " + points + " / 25");
				p("Comments: " + Feedback);
				// END OF TEST!!!
			}
	// HELPER METHOD FOR TEST: DO NOT MODIFY!!!
	// Generic method: <E> means it accepts ANY type and prints it.
	public static <E> void p(E item){
		System.out.println(item);
	}

	// Fields below here...
	private int[] d;                                              // private: only this class can change it


	// Constructor below here...

	// Constructor: keeps a reference to the caller's array (not a copy).
	public Lab01(int[] c) {

		this.d = c;
	}

	// Methods below here...

	// Returns how many elements the array holds. O(1).
	public int getSize() {
		return d.length;
	}

	// Returns the element at 'index', or -1 if the array is empty. O(1).
	public int getElement(int index) {
		if (d.length > 0) {
			return d[index];
		} else {                                                     // empty array
			return -1;                                                  // -1 instead of crashing
		}
	}

	// Returns the largest value, or -1 if empty. One pass: O(n).
	public int getMax() {


		if (d.length == 0) {                              // EDGE CASE: empty array
			return -1;
		}

		int largest = d[0];                               // assume the first element is the largest

		for (int i = 1; i < d.length; i++) {                         // index 0 is already in 'largest'
			if (largest < d[i]) {
				largest = d[i];
			}
		}
		return largest;
	}

	// Returns the total of all elements, 0 if empty. O(n).
	public int getSum() {
		if (d.length == 0) {                              // EDGE CASE: empty -> sum is 0
			return 0;
		}

		int sum = 0;

		for (int i = 0; i < d.length; i++) {
			sum = sum + d[i];
		}
		return sum;
	}

	// STATIC: belongs to the class, so the array is a parameter: Lab01.getStaticMin(b).
	public static int getStaticMin(int[] array) {
		if (array.length == 0) {                          // EDGE CASE: empty array
			return -1;
		}

		int least = array[0];                             // assume first is the smallest

		for(int i = 1; i < array.length; i++) {
			if (least > array[i]) {
				least = array[i];
			}
		}
		return least;
	}

}