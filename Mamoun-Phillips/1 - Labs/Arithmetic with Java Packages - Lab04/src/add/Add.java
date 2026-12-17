/*
 * ============================================================================
 *  Add.java  (package add)  -  one arithmetic operation as an OBJECT
 * ============================================================================
 *  Part of Lab04: each operation lives in its OWN package (folder src/add)
 *  and is used from Main/Lab04.java with "import add.Add;".
 *  This class has no main(); run Lab04.java to see it work.
 *
 *  OOP IDEAS SHOWN
 *    private fields n1, n2   -> ENCAPSULATION (only this class can touch them)
 *    constructor             -> sets the starting values on "new Add(a, b)"
 *    this.n1 = n1            -> 'this.n1' is the FIELD, 'n1' is the PARAMETER
 *    changeVals(...)         -> a MUTATOR (setter) that replaces both values
 *    toString()              -> overrides Object.toString() so printing the
 *                               object shows a readable equation
 *
 *  getResult() = n1 + n2  : Sum of the two numbers.
 *  EXAMPLE (from Lab04)  : 2 + 10 = 12  ->  after changeVals(3, 3): 3 + 3 = 6
 *  BIG-O : every method is O(1).
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/1 - Labs/Arithmetic with Java Packages - Lab04"
 *    javac -d out $(find src -name "*.java")
 *    java -cp out Main.Lab04
 * ============================================================================
 */
package add;                                      // must match the folder name src/add

public class Add {                                // public so other packages (Main) can use it

	private int n1;                                       // first operand (hidden from other classes)
	private int n2;                                       // second operand
	
	// Constructor: runs on "new Add(n1, n2)" and stores both numbers.
	public Add(int n1, int n2) {
		this.n1 = n1;                                     // field n1 = parameter n1
		this.n2 = n2;                                     // field n2 = parameter n2
	}
	
	// Returns the result of the operation using the CURRENT field values.
	public int getResult() {
		return n1 + n2;                           // int + int gives an int
	}
	
	// Mutator: replace both numbers (same object, new values).
	public void changeVals(int n1, int n2) {
		this.n1 = n1;                                     // overwrite field n1
		this.n2 = n2;                                     // overwrite field n2
	}
	
	// Readable form, e.g. "2 + 10 = 12". Called automatically by
	// string concatenation or println(object).
	public String toString() {
		return n1 + " + " + n2 + " = " + getResult(); // builds the equation text
	}
}
