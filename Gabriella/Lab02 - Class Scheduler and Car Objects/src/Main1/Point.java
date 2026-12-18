/*
 * Point (the "Lab2 Practice" version) - Building Java Programs chapter 8 lab: an (x, y) point with
 * distanceFromOrigin, distance, translate, quadrant, flip and toString. No main() here: run PointClient
 * or PointMain in this folder.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main1.PointMain
 */
package Main1;

public class Point {
	int x;                                      // fields: every Point object has its own x and y
	int y;

	// Distance to (0, 0): sqrt(x^2 + y^2).
	public double distanceFromOrigin() {
		double dist = Math.sqrt(x*x + y*y);
		return dist;
	}

	// Distance to another point: sqrt(dx^2 + dy^2).
	public double distance(Point other) {
		int dx = other.x - x;
		int dy = other.y - y;
		double dist = Math.sqrt(dx*dx + dy*dy);
		return dist;
	}

	// Moves the point by (dx, dy).
	public void translate(int dx, int dy) {
		x = x + dx;
		y = y + dy;
	}

	// "(8, 2)": used automatically when a Point is printed.
	public String toString() {
		return "(" + x + ", " + y + ")";
	}

	// 1-4 for the quadrant this point is in; 0 if it is on an axis.
	// (Finished: it now uses this point's own x and y, which is how PointMain calls it, and returns 0 at the end.)
	public int quadrant() {

		if(x > 0 && y > 0) {
			return 1;                           // top right
		}

		if(x < 0 && y > 0) {
			return 2;                           // top left
		}

		if(x < 0 && y < 0) {
			return 3;                           // bottom left
		}

		if(x > 0 && y < 0) {
			return 4;                           // bottom right
		}

		return 0;                               // on the x or y axis
	}

	// Swaps x and y and negates both: (81, 21) -> (-21, -81).
	public void flip() {
		int oldX = x;                           // save x before it is overwritten
		x = -y;
		y = -oldX;
	}
}
