/*
 * TimeSpan - reads two times like 9:30am 11:45pm (split with StringTokenizer) and prints the hours,
 * then the minutes, from the first to the second: 14 and 15 for that example. If the second time is
 * earlier, it is taken as the next day (11:00pm 1:30am -> 2 and 30).
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab02 - Class Scheduler and Car Objects"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main8.TimeSpan
 */
package Main8;
import java.util.Scanner;
import java.util.StringTokenizer;

public class TimeSpan {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.println("Enter two different times for a calculation difference");
		String response = scanner.nextLine();                   // e.g. "9:30am 11:45pm"
		scanner.close();

		StringTokenizer st = new StringTokenizer(response, " ");   // split at the space

		String time1 = st.nextToken().trim();                   // "9:30am"
		String time2 = st.nextToken().trim();                   // "11:45pm"

		int start = minutesSinceMidnight(time1);
		int end = minutesSinceMidnight(time2);
		int span = end - start;
		if (span < 0) {
			span = span + 24 * 60;                              // second time is on the next day
		}

		System.out.println(span / 60);                          // hours
		System.out.println(span % 60);                          // minutes
	}

	// "9:30am" -> 570 (9 * 60 + 30). 12am counts as hour 0 and 12pm as hour 12.
	public static int minutesSinceMidnight(String time) {
		StringTokenizer parts = new StringTokenizer(time, ":"); // "9" and "30am"
		int hour = Integer.parseInt(parts.nextToken());
		String minutesFull = parts.nextToken();
		int minutes = Integer.parseInt(minutesFull.substring(0, 2));   // the two digits
		String suffix = minutesFull.substring(2).toLowerCase();        // "am" or "pm"

		hour = hour % 12;                                       // 12 -> 0
		if (suffix.equals("pm")) {
			hour = hour + 12;
		}
		return hour * 60 + minutes;
	}
}
