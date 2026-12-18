/*
 * Point - Building Java Programs chapter 8 exercises: quadrant(), flip() and manhattanDistance()
 * for an (x, y) point. No main() here: run PointMain.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main7.PointMain
 */
package Main7;

public class Point {
	
	int x;
	int y;
	
	// 1-4 for the quadrant the point is in; 0 if it is on an axis.
	public int quadrant() {
		
		if (x > 0 && y > 0) {                   // top right
			return 1;
		}
		
		if (x < 0 && y > 0) {
			return 2;
		}
		
		if (x < 0 && y < 0) {
			return 3;
		}
		
		if (x > 0 && y < 0) {
			return 4;
		}
		return 0;                               // on the x or y axis
	}
	
	// Swaps x and y and negates both: (81, 21) -> (-21, -81).
	public void flip() {
		int a;
		
		a = x;                                  // save x before it is overwritten
		x = y;
		y = a;
		
		x = x * -1;
		y = y * -1;
	}
	
	// "City block" distance: |dx| + |dy|.
	public int manhattanDistance(Point other) {
		return Math.abs(other.x - x) + Math.abs(other.y - y);
	}
	
	// "(81, 21)", matching the expected output in PointMain (it used to print java.awt.Point[x=81, y=21]).
	public String toString() {
		return "(" + x + ", " + y + ")";
	}
}
