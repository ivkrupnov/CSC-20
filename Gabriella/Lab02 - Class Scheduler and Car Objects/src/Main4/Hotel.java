/*
 * Hotel - a hotel that keeps a list of Room objects (floor, number, type, availability).
 * checkIn(type) gives out the first free room of that type, checkOut(number) frees it again, and
 * countAvailable(type) counts the free rooms. main() adds 18 rooms and tries a few check-ins.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main4.Hotel
 */
package Main4;

import java.util.ArrayList;

public class Hotel {
	public static void main(String[] args) {
		Room room1 = new Room(1, 1, "Single-Room", true);
		Room room2 = new Room(1, 2, "Double-Room", false);
		Room room3 = new Room(1, 3, "Twin-Room", false);
		Room room4 = new Room(1, 4, "Double-Room", true);
		Room room5 = new Room(1, 5, "Single-Room", true);
		Room room6 = new Room(1, 6, "Twin-Room", false);
		
		Room room7 = new Room(2, 7, "Twin-Room", true);
		Room room8 = new Room(2, 8, "Twin-Room", true);
		Room room9 = new Room(2, 9, "Single-Room", true);
		Room room10 = new Room(2, 10, "Double-Room", false);
		Room room11 = new Room(2, 11, "Single-Room", false);
		Room room12 = new Room(2, 12, "Double-Room", false);
		
		Room room13 = new Room(3, 13, "Single-Room", true);
		Room room14 = new Room(3, 14, "Double-Room", false);
		Room room15 = new Room(3, 15, "Single-Room", true);
		Room room16 = new Room(3, 16, "Double-Room", false);
		Room room17 = new Room(3, 17, "Single-Room", true);
		Room room18 = new Room(3, 18, "Double-Room", false);
		
		Hotel hotel = new Hotel();                           // empty hotel, then add the 18 rooms
		hotel.addRoom(room1);
		hotel.addRoom(room2);
		hotel.addRoom(room3);
		hotel.addRoom(room4);
		hotel.addRoom(room5);
		hotel.addRoom(room6);
		hotel.addRoom(room7);
		hotel.addRoom(room8);
		hotel.addRoom(room9);
		hotel.addRoom(room10);
		hotel.addRoom(room11);
		hotel.addRoom(room12);
		hotel.addRoom(room13);
		hotel.addRoom(room14);
		hotel.addRoom(room15);
		hotel.addRoom(room16);
		hotel.addRoom(room17);
		hotel.addRoom(room18);

		System.out.println("Free twin rooms: " + hotel.countAvailable("Twin-Room"));   // 2 (rooms 7 and 8)
		System.out.println("Twin room: " + hotel.checkIn("Twin-Room"));          // 7  (first free twin room)
		System.out.println("Twin room: " + hotel.checkIn("Twin-Room"));          // 8
		System.out.println("Twin room: " + hotel.checkIn("Twin-Room"));          // -1 (none left)
		System.out.println("Room 7 checked out: " + hotel.checkOut(7));          // true
		System.out.println("Twin room: " + hotel.checkIn("Twin-Room"));          // 7 again
		System.out.println("Single room: " + hotel.checkIn("Single-Room"));      // 1
	}
	
	private ArrayList<Room> rooms;                          // every room in the hotel
	
	public Hotel() {
		rooms = new ArrayList<Room>();
	}
	
	public void addRoom(Room r) {
		rooms.add(r);
	} 
	
	// Gives out the first available room of this type: marks it taken and returns its number,
	// or -1 if no room of that type is free. O(n).
	public int checkIn(String roomType) {
		for (int i = 0; i < rooms.size(); i++) {
			if (rooms.get(i).getRoomType().equals(roomType) && rooms.get(i).isAvailable()) {
				rooms.get(i).setAvailability(false);         // the room is now taken
				return rooms.get(i).getRoomNumber();
			}
		}
		return -1;                                           // nothing free of that type
	}

	// Frees a room again. Returns false if there is no such room or it was not taken.
	public boolean checkOut(int roomNumber) {
		for (int i = 0; i < rooms.size(); i++) {
			if (rooms.get(i).getRoomNumber() == roomNumber && !rooms.get(i).isAvailable()) {
				rooms.get(i).setAvailability(true);
				return true;
			}
		}
		return false;
	}

	// How many rooms of this type are free right now.
	public int countAvailable(String roomType) {
		int count = 0;
		for (Room r : rooms) {                               // for-each: r is each Room in turn
			if (r.getRoomType().equals(roomType) && r.isAvailable()) {
				count++;
			}
		}
		return count;
	}
}
