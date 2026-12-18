/*
 * ClockTime - Building Java Programs chapter 8 exercise: an hour:minute AM/PM time.
 * advance(minutes) moves it forward and prints it, e.g. 6:27 PM + 1 -> 6:28 PM, and wraps past midnight.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main10.ClockTime
 */
package Main10;

//A ClockTime object represents an hour:minute time during
//the day or night, such as 10:45 AM or 6:27 PM.
public class ClockTime {
	public static void main(String[] args) {
		ClockTime time = new ClockTime(6, 27, "pm");
		time.advance(1);       //  6:28 PM
		time.advance(30);      //  6:58 PM
		time.advance(5);       //  7:03 PM
		time.advance(60);      //  8:03 PM
		time.advance(128);     // 10:11 PM
		time.advance(180);     //  1:11 AM
		time.advance(1440);    //  1:11 AM  (1 day later)
		time.advance(21075);   //  4:26 PM  (2 weeks later)
	}

	private int hour;          // 1..12
	private int minute;        // 0..59
	private String amPm;       // "AM" or "PM"

	// Constructs a new time for the given hour/minute
	public ClockTime(int hour, int minute, String amPm) {
		this.hour = hour;
		this.minute = minute;
		this.amPm = amPm.toUpperCase();         // "pm" -> "PM"
	}

	// returns the field values
	public int getHour() {
		return hour;
	}

	public int getMinute() {
		return minute;
	}

	public String getAmPm() {
		return amPm;
	}

	// returns a String for this time; for example, "6:27 PM"
	public String toString() {
		String minuteString = (minute < 10) ? "0" + minute : "" + minute;   // 3 -> "03"
		return hour + ":" + minuteString + " " + amPm;
	}

	// Moves the time forward by minsPassing minutes and prints it.
	// Works in "minutes since midnight", so 12 o'clock and passing midnight are handled correctly.
	public void advance(int minsPassing) {
		int hour24 = hour % 12;                     // 12 AM -> 0, 1..11 stay the same
		if (amPm.equals("PM")) {
			hour24 = hour24 + 12;                   // 12 PM -> 12, 1 PM -> 13, ...
		}
		int total = (hour24 * 60 + minute + minsPassing) % (24 * 60);   // wrap around one day

		hour24 = total / 60;
		minute = total % 60;
		amPm = (hour24 >= 12) ? "PM" : "AM";
		hour = hour24 % 12;
		if (hour == 0) {
			hour = 12;                              // 0:xx is shown as 12:xx
		}
		System.out.println(this);                   // calls toString()
	}

}
