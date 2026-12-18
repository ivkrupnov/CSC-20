/*
 * Point - Building Java Programs chapter 8 lab: an (x, y) point with distanceFromOrigin, distance,
 * translate and toString. No main() here: run PointClient.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main4.PointClient
 */
package Main4;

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
	
	// Moves the point by (dx, dy): changes this object's state.
	public void translate(int dx, int dy) {
		x = x + dx;
		y = y + dy;
	}
	
	// Used automatically when a Point is printed: "(8, 2)".
	public String toString() {
		return "(" + x + ", " + y + ")";
	}
}
