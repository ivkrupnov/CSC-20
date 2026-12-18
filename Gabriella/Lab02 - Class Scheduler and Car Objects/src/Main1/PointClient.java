/*
 * PointClient (the "Lab2 Practice" version) - makes two Point objects, moves them and prints them,
 * using the Point class in this folder.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main1.PointClient
 */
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
package Main1;
//import java.awt.Point;

public class PointClient {
	public static void main(String[] args) {

		// construct two Point objects, one at (8, 2) and one at (4, 3)
		
		Point point1 = new Point();             // new object: x and y start at 0
		point1.x = 8;
		point1.y = 2;
		
		Point point2 = new Point();
		point2.x = 4;
		point2.y = 3;

		// display the two Point objects' state
		System.out.println("p1 is " + point1);
		System.out.println("p2 is " + point2);

		// display p1 distance from origin
		double point1DistanceFromOrigin = point1.distanceFromOrigin();
		System.out.println("p1's distance from origin is " + point1DistanceFromOrigin);

		// translate p1 to (9, 4)
		// translate p2 to (3, 13)
		
		point1.translate(1, 2);                 // (8, 2) -> (9, 4)
		point2.translate(-1, 10);               // (4, 3) -> (3, 13)
		
		//Point.translate
		//PointClient

		// display the two Point objects' state again
		System.out.println("p1 is now " + point1);
		System.out.println("p2 is now "+ point2);
	}
}
