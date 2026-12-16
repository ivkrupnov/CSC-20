/*
 * ============================================================================
 *  Lab04.java  (package Main)  -  Arithmetic with Java PACKAGES
 * ============================================================================
 *  WHAT IT DOES
 *    Imports five classes, each in its own package (add, subtract, multiply,
 *    divide, modulo), creates one object of each, prints it, changes its
 *    values with changeVals(), and prints it again.
 *
 *  FOLDER LAYOUT (package name = folder name under src/)
 *    src/Main/Lab04.java        package Main;      <- has main()
 *    src/add/Add.java           package add;
 *    src/subtract/Subtract.java package subtract;
 *    src/multiply/Multiply.java package multiply;
 *    src/divide/Divide.java     package divide;
 *    src/modulo/Modulo.java     package modulo;
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Lab04 - Arithmetic with Java Packages"
 *       (the folder that contains src/).
 *    2. Open src/Main/Lab04.java and click "Run" above main().
 *
 *  HOW TO RUN IN A TERMINAL (compile everything from src/)
 *    cd "Lab04 - Arithmetic with Java Packages/src"
 *    javac Main/Lab04.java add/Add.java subtract/Subtract.java multiply/Multiply.java divide/Divide.java modulo/Modulo.java
 *    java Main.Lab04
 *
 *  EXPECTED OUTPUT
 *    2 + 10 = 12
 *    Changed Values: 3 + 3 = 6
 *    3 / 5 = 0                  <- integer division drops the .6
 *    Changed Values: 4 / 4 = 1
 *    3 % 5 = 3                  <- remainder
 *    Changed Values: 4 % 4 = 0
 *    3 * 5 = 15
 *    Changed Values: 4 * 4 = 16
 *    3 - 5 = -2
 *    Changed Values: 4 - 4 = 0
 * ============================================================================
 */
package Main;                                             // this file is in src/Main

import add.Add;                                           // import = use a class from another package
import divide.Divide;
import modulo.Modulo;
import multiply.Multiply;
import subtract.Subtract;

public class Lab04 {
	public static void main(String[] args) {              // entry point

		Add a = new Add(2, 10);                           // create an Add object holding 2 and 10
		System.out.println(a.toString());                 // "2 + 10 = 12"
		a.changeVals(3, 3);                               // same object, new values
		System.out.println("Changed Values: " + a.toString()); // "3 + 3 = 6"

		Divide b = new Divide(3, 5);                      // Divide object
		System.out.println(b.toString());                 // "3 / 5 = 0" (integer division)
		b.changeVals(4, 4);
		System.out.println("Changed Values: " + b.toString()); // "4 / 4 = 1"

		Modulo c = new Modulo(3, 5);                      // Modulo object
		System.out.println(c.toString());                 // "3 % 5 = 3"
		c.changeVals(4, 4);
		System.out.println("Changed Values: " + c.toString()); // "4 % 4 = 0"

		Multiply d = new Multiply(3, 5);                  // Multiply object
		System.out.println(d.toString());                 // "3 * 5 = 15"
		d.changeVals(4, 4);
		System.out.println("Changed Values: " + d.toString()); // "4 * 4 = 16"

		Subtract f = new Subtract(3, 5);                  // Subtract object
		System.out.println(f.toString());                 // "3 - 5 = -2"
		f.changeVals(4, 4);
		System.out.println("Changed Values: " + f.toString()); // "4 - 4 = 0"

	}
}
