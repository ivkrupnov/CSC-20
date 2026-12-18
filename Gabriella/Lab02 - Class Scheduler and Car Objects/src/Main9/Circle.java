/*
 * Circle - Building Java Programs chapter 8 exercise: a circle with a center (centerX, centerY) and a
 * radius, with getArea(), getCircumference(), contains(x, y) and toString().
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main9.Circle
 */
package Main9;

public class Circle {
	public static void main(String[]args) {
		Circle c = new Circle(10, 20, 5);
		System.out.println(c);                                     // Circle[center=(10, 20), radius=5]
		System.out.println("Area: " + c.getArea());                // 78.53981633974483
		System.out.println("Circumference: " + c.getCircumference());   // 31.41592653589793
		System.out.println("Contains (12, 23)? " + c.contains(12, 23)); // true  (distance 3.6 <= 5)
		System.out.println("Contains (20, 20)? " + c.contains(20, 20)); // false (distance 10 > 5)
	}

	private int centerX;
	private int centerY;
	private int radius;

	public Circle(int centerX, int centerY, int radius) {
		this.centerX = centerX;                                    // this.field = parameter
		this.centerY = centerY;
		this.radius = radius;
	}

	public int getCenterX() {
		return centerX;
	}

	public int getCenterY() {
		return centerY;
	}

	public int getRadius() {
		return radius;
	}

	// pi * r^2
	public double getArea() {
		return Math.PI * radius * radius;
	}

	// 2 * pi * r
	public double getCircumference() {
		return 2 * Math.PI * radius;
	}

	// True if (x, y) is inside the circle or on its edge: distance to the center <= radius.
	public boolean contains(int x, int y) {
		int dx = x - centerX;
		int dy = y - centerY;
		return Math.sqrt(dx * dx + dy * dy) <= radius;
	}

	public String toString() {
		return "Circle[center=(" + centerX + ", " + centerY + "), radius=" + radius + "]";
	}

}
