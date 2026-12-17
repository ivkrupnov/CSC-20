/*
 * ============================================================================
 *  Divide.java  (package divide)  -  one arithmetic operation as an OBJECT
 * ============================================================================
 *  Part of Lab04: each operation lives in its OWN package (folder src/divide)
 *  and is used from Main/Lab04.java with "import divide.Divide;".
 *  This class has no main(); run Lab04.java to see it work.
 *
 *  OOP IDEAS SHOWN
 *    private fields n1, n2   -> ENCAPSULATION (only this class can touch them)
 *    constructor             -> sets the starting values on "new Divide(a, b)"
 *    this.n1 = n1            -> 'this.n1' is the FIELD, 'n1' is the PARAMETER
 *    changeVals(...)         -> a MUTATOR (setter) that replaces both values
 *    toString()              -> overrides Object.toString() so printing the
 *                               object shows a readable equation
 *
 *  getResult() = n1 / n2  : INTEGER division: the decimal part is dropped (3 / 5 = 0, not 0.6).
 *  EXAMPLE (from Lab04)  : 3 / 5 = 0  ->  after changeVals(4, 4): 4 / 4 = 1
 *  EDGE CASE: n2 == 0 throws ArithmeticException (/ by zero). A safe
 *             version would check if (n2 == 0) before dividing.
 *  BIG-O : every method is O(1).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/1 - Labs/Arithmetic with Java Packages - Lab04"
 *    javac -d out $(find src -name "*.java")
 *    java -cp out Main.Lab04
 * ============================================================================
 */
package divide;                                   // must match the folder name src/divide

public class Divide {                             // public so other packages (Main) can use it
	private int n1;                                       // first operand (hidden from other classes)
	private int n2;                                       // second operand
	
	// Constructor: runs on "new Divide(n1, n2)" and stores both numbers.
	public Divide(int n1, int n2) {
		this.n1 = n1;                                     // field n1 = parameter n1
		this.n2 = n2;                                     // field n2 = parameter n2
	}
	
	// Returns the result of the operation using the CURRENT field values.
	public int getResult() {
		return n1 / n2;                           // int / int gives an int
	}
	
	// Mutator: replace both numbers (same object, new values).
	public void changeVals(int n1, int n2) {
		this.n1 = n1;                                     // overwrite field n1
		this.n2 = n2;                                     // overwrite field n2
	}
	
	// Readable form, e.g. "3 / 5 = 0". Called automatically by
	// string concatenation or println(object).
	public String toString() {
		return n1 + " / " + n2 + " = " + getResult(); // builds the equation text
	}
}
