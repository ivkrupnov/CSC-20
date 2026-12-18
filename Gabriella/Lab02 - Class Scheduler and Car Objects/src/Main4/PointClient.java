/*
 * PointClient - Building Java Programs chapter 8 lab client: makes two Point objects, moves them
 * and prints them.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main4.PointClient
 */
package Main4;

/*
Building Java Programs, Lab, Chapter 8

This client program uses Point objects.
Expected output:

p1 is (8, 2)
p2 is (4, 3)
p1's distance from origin is 8.246211251235321
p1 is now (9, 4)
p2 is now (3, 13)
*/

public class PointClient {
	public static void main(String[] args) {

		// construct two Point objects, one at (8, 2) and one at (4, 3)
		Point p1 = new Point();                 // new object: x and y start at 0
		p1.x = 8;
		p1.y = 2;
		
		Point p2 = new Point();
		p2.x = 4;
		p2.y = 3;
		
		p1.distance(p2);                        // (result not used)
		
		p2.distance(p1);
		

		// display the two Point objects' state
		System.out.println("p1 is " + "(" + p1.x + ", " + p1.y + ")");
		System.out.println("p2 is " + "(" + p2.x + ", " + p2.y + ")");

		// display p1 distance from origin
		System.out.println("p1's distance from origin is " + p1.distanceFromOrigin());

		// translate p1 to (9, 4)
		// translate p2 to (3, 13)
		p1.translate(1, 2);                     // (8, 2) -> (9, 4)
		p2.translate(-1, 10);                   // (4, 3) -> (3, 13)

		// display the two Point objects' state again
		System.out.println("p1 is now "  + "(" + p1.x + ", " + p1.y + ")");
		System.out.println("p2 is now "  + "(" + p2.x + ", " + p2.y + ")");
	}
}

