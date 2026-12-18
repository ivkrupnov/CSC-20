/*
 * Room - one hotel room: floor, number, type and availability, with getters and setAvailability().
 * No main() here: run Hotel.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main4.Hotel
 */
package Main4;

public class Room {
	
	private int floorNumber;
	private int roomNumber;
	private boolean availability;                // true = free, false = taken
	private String roomType;
	
	
	// this.field = parameter for each value
	public Room (int floorNumber, int roomNumber, String roomType, boolean availability) {
		this.floorNumber = floorNumber;
		this.roomNumber = roomNumber;
		this.availability = availability;
		this.roomType = roomType;
	}
	
	public int getFloorNumber() {
		return this.floorNumber;
	}
	
	public int getRoomNumber() {
		return this.roomNumber;
	}
	
	public boolean isAvailable() {
		return this.availability;
	}
	
	public String getRoomType() {
		return this.roomType;
	}
	
	public void setAvailability(boolean availability) {
		this.availability = availability;
	}
}
