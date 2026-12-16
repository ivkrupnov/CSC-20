/*
 * ============================================================================
 *  Lab02.java  (package Main2)  -  Movie Record Parsing
 * ============================================================================
 *  WHAT IT DOES
 *    Each movie is ONE string with fields separated by '*':
 *        "Title*Year*Star*Runtime"
 *    The program splits (parses) every record with StringTokenizer, converts
 *    the year to int and the runtime to float, stores each field in its own
 *    PARALLEL array, then prints the four lists (titles, years, stars, runtimes).
 *
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Lab02 - Movie Record Parsing".
 *    2. Open src/Main2/Lab02.java and click "Run" above main().
 *
 *  HOW TO RUN IN A TERMINAL (package Main2 -> run from src/)
 *    cd "Lab02 - Movie Record Parsing/src"
 *    javac Main2/Lab02.java
 *    java Main2.Lab02
 *
 *  DATA STRUCTURE : PARALLEL ARRAYS - titles[i], years[i], stars[i] and
 *                   runtimes[i] all describe the SAME movie i.
 *  TIME           : O(n * f) where n = movies (5), f = fields per record (4)
 *                   -> effectively O(n).
 *
 *  TRACE record 1: "The Godfather*1972*Al Pacino*2.92"
 *    nextToken() -> "The Godfather"   -> titles[1]
 *    nextToken() -> "1972"            -> Integer.parseInt -> years[1] = 1972
 *    nextToken() -> "Al Pacino"       -> stars[1]
 *    nextToken() -> "2.92"            -> Float.parseFloat -> runtimes[1] = 2.92f
 *
 *  OUTPUT (each value is followed by a blank line because of the "\n")
 *    -----MOVIES-----  Shawshank Redemption, The Godfather, ...
 *    -----YEARS-----   1994, 1972, 1980, 2004, 2015
 *    -----STARS-----   Tim Robbins, Al Pacino, ...
 *    -----RUNTIMES-----2.36, 2.92, 2.15, 2.2, 2.45
 *
 *  ALTERNATIVE: raw.split("\\*") would also work ('*' must be escaped in a
 *               regex). StringTokenizer takes plain delimiter characters.
 * ============================================================================
 */
package Main2;                                            // file lives in src/Main2
import java.util.StringTokenizer;                         // splits a string into tokens by delimiters

public class Lab02{                                       // class name = file name
	public static void main(String[] args){               // entry point
		// My code to dynamically create a small movie database (DO NOT MODIFY OR REMOVE!)
		String[] movies = new String[5];                  // array of 5 raw records
		movies[0] = "Shawshank Redemption*1994*Tim Robbins*2.36";
		movies[1] = "The Godfather*1972*Al Pacino*2.92";
		movies[2] = "Raging Bull*1980*Robert De Niro*2.15";
		movies[3] = "Million Dollar Baby*2004*Hilary Swank*2.2";
		movies[4] = "Straight Outta Compton*2015*Jason Mitchell*2.45";
		// End of code

		// TODO: Write your code to parse the data, and display the data in a meaningful way...
		// (Use the instructions in the hand out to complete the assignment for full credit)

		String[] titles = new String[movies.length];      // parallel array 1: titles
		int[] years = new int[movies.length];             // parallel array 2: years (as numbers)
		String[] stars = new String[movies.length];       // parallel array 3: lead actor
		float[] runtimes = new float[movies.length];      // parallel array 4: runtime in hours

		for(int i = 0; i < movies.length; i++) {          // parse each record
			String raw = movies[i];                       // e.g. "Raging Bull*1980*Robert De Niro*2.15"
			StringTokenizer st = new StringTokenizer(raw, "*"); // '*' is the delimiter

			String title = st.nextToken().trim();         // 1st token; trim() removes stray spaces
			String year = st.nextToken().trim();          // 2nd token (still text)
			String star = st.nextToken().trim();          // 3rd token
			String runtime = st.nextToken().trim();       // 4th token (still text)

			titles[i] = title;                            // store in slot i
			years[i] = Integer.parseInt(year);            // "1980" -> 1980 (NumberFormatException if not a number)
			stars[i] = star;
			runtimes[i] = Float.parseFloat(runtime);      // "2.15" -> 2.15f

		}

		System.out.println("-----MOVIES-----\n");         // section header + blank line

		for (int i = 0; i < movies.length; i++) {         // print every title
			System.out.println(titles[i] + "\n");

		}

		System.out.println("-----YEARS-----\n");

		for (int i = 0; i < movies.length; i++) {         // print every year
			System.out.println(years[i] + "\n");
		}

		System.out.println("-----STARS-----\n");

		for (int i = 0; i < movies.length; i++) {         // print every star
			System.out.println(stars[i] + "\n");
		}

		System.out.println("-----RUNTIMES-----\n");

		for (int i = 0; i < movies.length; i++) {         // print every runtime
			System.out.println(runtimes[i] + "\n");
		}



}
}