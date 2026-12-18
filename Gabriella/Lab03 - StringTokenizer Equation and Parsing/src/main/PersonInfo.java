/*
 * PersonInfo - Lab Assignment 3, part 2: parses text like "Name: Bob Age: 45 Hair Color: Brown Eye Color: Blue"
 * with a StringTokenizer and stores the values in a PersonInfo object, then prints them.
 * Press Enter at the prompt to use that example.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab03 - StringTokenizer Equation and Parsing"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out main.PersonInfo
 */
package main;

import java.util.Scanner;
import java.util.StringTokenizer;

public class PersonInfo {
	// The labels, in the order they appear in the text.
	private static final String[] LABELS = {"Name", "Age", "Hair Color", "Eye Color"};

	private String name;                           // the stored information
	private int age;
	private String hairColor;
	private String eyeColor;

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		System.out.println("Type: Name: ... Age: ... Hair Color: ... Eye Color: ...  (or press Enter for the example)");
		String line = input.hasNextLine() ? input.nextLine().trim() : "";
		input.close();
		if (line.isEmpty()) {
			line = "Name: Bob Age: 45 Hair Color: Brown Eye Color: Blue";
		}

		PersonInfo person = PersonInfo.parse(line);
		System.out.println(person);
	}

	// Splits at each ':'. "Name: Bob Age: 45 ..." gives "Name", " Bob Age", " 45 Hair Color", ...
	// Every piece after the first is "value + the next label", so the known next label is cut off the end.
	public static PersonInfo parse(String text) {
		StringTokenizer st = new StringTokenizer(text, ":");
		String[] pieces = new String[st.countTokens()];
		for (int i = 0; i < pieces.length; i++) {
			pieces[i] = st.nextToken().trim();
		}

		String[] values = new String[LABELS.length];
		for (int i = 1; i < pieces.length && i <= LABELS.length; i++) {
			String value = pieces[i];
			if (i < LABELS.length && value.endsWith(LABELS[i])) {
				value = value.substring(0, value.length() - LABELS[i].length()).trim();   // drop the next label
			}
			values[i - 1] = value;
		}

		PersonInfo p = new PersonInfo();
		p.name = values[0];
		p.age = values[1] == null ? 0 : Integer.parseInt(values[1]);    // "45" -> 45
		p.hairColor = values[2];
		p.eyeColor = values[3];
		return p;
	}

	public String getName() { return name; }
	public int getAge() { return age; }
	public String getHairColor() { return hairColor; }
	public String getEyeColor() { return eyeColor; }

	public String toString() {
		return "Name = " + name + ", Age = " + age + ", Hair Color = " + hairColor + ", Eye Color = " + eyeColor;
	}
}
