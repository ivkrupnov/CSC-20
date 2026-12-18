/*
 * Divide - one Lab04 operation as an object: n1 / n2.  (int / int drops the decimals)
 * It is in package 'divide' (folder src/divide); Lab04.java imports it. No main() here: run Lab04.
 * Shows encapsulation (private fields), a constructor, a setter (changeVals) and toString().
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/Arithmetic with Java Packages - Lab04"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.Lab04
 */

package divide;

public class Divide {                                          // public: other packages can use it
	private int n1;                                               // private: only this class can change n1 and n2
	private int n2;
	
	// Constructor: runs on new Divide(n1, n2). this.n1 is the field, n1 the parameter.
	public Divide(int n1, int n2) {
		this.n1 = n1;
		this.n2 = n2;
	}
	
	// Result from the current values.
	public int getResult() {
		return n1 / n2;
	}
	
	// Setter: same object, new values.
	public void changeVals(int n1, int n2) {
		this.n1 = n1;
		this.n2 = n2;
	}
	
	// Text like "3 / 5 = 0"; println(object) calls this automatically.
	public String toString() {
		return n1 + " / " + n2 + " = " + getResult();
	}
}
