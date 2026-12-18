/*
 * Truck - Lab Practice 2, Option 2: a car of one type (a pickup truck) you can drive from a Scanner menu.
 * Driving adds to the mileage and burns fuel (more with cargo), refueling fills the tank, and the truck
 * refuses to drive farther than its fuel allows.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main13.Truck
 */
package Main13;

import java.util.Scanner;

public class Truck {
	private String model;
	private double mileage;                  // total miles driven
	private double fuel;                     // gallons in the tank
	private double tankSize;                 // gallons when full
	private double mpg;                      // miles per gallon when empty
	private int cargoPounds = 0;

	public Truck(String model, double tankSize, double mpg) {
		this.model = model;
		this.tankSize = tankSize;
		this.fuel = tankSize;                // starts full
		this.mpg = mpg;
	}

	// Miles per gallon right now: every 1000 lb of cargo costs 10%.
	public double currentMpg() {
		return mpg * Math.max(0.5, 1 - 0.1 * cargoPounds / 1000.0);
	}

	// Drives the given miles if there is enough fuel; mileage goes up and fuel goes down.
	public boolean drive(double miles) {
		double gallonsNeeded = miles / currentMpg();
		if (miles <= 0 || gallonsNeeded > fuel) {
			return false;
		}
		mileage += miles;
		fuel -= gallonsNeeded;
		return true;
	}

	// Fills the tank; returns the gallons added.
	public double refuel() {
		double added = tankSize - fuel;
		fuel = tankSize;
		return added;
	}

	// Cargo can be 0 to 2000 lb.
	public boolean load(int pounds) {
		if (pounds < 0 || cargoPounds + pounds > 2000) {
			return false;
		}
		cargoPounds += pounds;
		return true;
	}

	public void unload() {
		cargoPounds = 0;
	}

	public double range() {
		return fuel * currentMpg();          // miles left on this tank
	}

	public String toString() {
		return String.format("%s | %.1f miles | fuel %.1f/%.0f gal | cargo %d lb | range %.0f miles",
				model, mileage, fuel, tankSize, cargoPounds, range());
	}

	public static void main(String[] args) {
		Truck truck = new Truck("Pickup Truck", 20, 18);      // 20-gallon tank, 18 mpg
		Scanner input = new Scanner(System.in);

		while (true) {
			System.out.println("\n" + truck);
			System.out.println("1. Drive  2. Load cargo  3. Unload  4. Refuel  0. Park and quit");
			System.out.print("Choice: ");
			if (!input.hasNextLine()) {
				break;
			}
			String choice = input.nextLine().trim();
			if (choice.equals("0")) {
				break;
			} else if (choice.equals("1")) {
				double miles = readNumber(input, "Miles to drive: ");
				System.out.println(truck.drive(miles) ? "Vroom! Drove " + miles + " miles." : "Can't: not enough fuel (or not a positive distance).");
			} else if (choice.equals("2")) {
				int pounds = (int) readNumber(input, "Pounds of cargo: ");
				System.out.println(truck.load(pounds) ? "Loaded." : "Too heavy: the limit is 2000 lb.");
			} else if (choice.equals("3")) {
				truck.unload();
				System.out.println("Unloaded.");
			} else if (choice.equals("4")) {
				System.out.printf("Added %.1f gallons.%n", truck.refuel());
			}
		}
		System.out.println("Parked. Final: " + truck);
		input.close();
	}

	// Reads a number; anything that isn't a number counts as 0.
	private static double readNumber(Scanner input, String prompt) {
		System.out.print(prompt);
		if (!input.hasNextLine()) {
			return 0;
		}
		try {
			return Double.parseDouble(input.nextLine().trim());
		} catch (NumberFormatException e) {
			return 0;
		}
	}
}
