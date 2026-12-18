/*
 * Lab04 - Arithmetic with Java Packages
 * Each operation (add, subtract, multiply, divide, modulo) is a class in its own package,
 * which is a folder under src/. main() imports them, makes one object of each, prints it,
 * changes its numbers with changeVals() and prints it again.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/Arithmetic with Java Packages - Lab04"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.Lab04
 */

package Main;                                             // this file is in src/Main

import add.Add;                                                // use a class from another package
import divide.Divide;
import modulo.Modulo;
import multiply.Multiply;
import subtract.Subtract;

public class Lab04 {
	public static void main(String[] args) {

		Add a = new Add(2, 10);                           // create an Add object holding 2 and 10
		System.out.println(a.toString());                 // "2 + 10 = 12"
		a.changeVals(3, 3);
		System.out.println("Changed Values: " + a.toString()); // "3 + 3 = 6"

		Divide b = new Divide(3, 5);
		System.out.println(b.toString());                 // "3 / 5 = 0" (integer division)
		b.changeVals(4, 4);
		System.out.println("Changed Values: " + b.toString()); // "4 / 4 = 1"

		Modulo c = new Modulo(3, 5);
		System.out.println(c.toString());                 // "3 % 5 = 3"
		c.changeVals(4, 4);
		System.out.println("Changed Values: " + c.toString()); // "4 % 4 = 0"

		Multiply d = new Multiply(3, 5);
		System.out.println(d.toString());                 // "3 * 5 = 15"
		d.changeVals(4, 4);
		System.out.println("Changed Values: " + d.toString()); // "4 * 4 = 16"

		Subtract f = new Subtract(3, 5);
		System.out.println(f.toString());                 // "3 - 5 = -2"
		f.changeVals(4, 4);
		System.out.println("Changed Values: " + f.toString()); // "4 - 4 = 0"

	}
}
