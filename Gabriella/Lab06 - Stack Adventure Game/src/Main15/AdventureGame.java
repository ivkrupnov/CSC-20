/*
 * AdventureGame - Lab Practice 6: "Locked in the Lab", a text adventure with 6 scenes. Three rooms each
 * hide a puzzle that reveals one digit of the exit door's code (shown as _ _ _ until found).
 * A Stack remembers every scene you came from, so "go back" always returns to the previous one.
 * Type an option (e.g. "turn left", "solve", "go back") or its number; "quit" ends the game.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab06 - Stack Adventure Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main15.AdventureGame
 */
package Main15;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.Stack;

public class AdventureGame {
	private Stack<Scene> history = new Stack<>();   // scenes visited before this one (top = the last one)
	private Scene current;
	private char[] code = {'_', '_', '_'};          // filled in as puzzles are solved
	private Scene exitDoor;
	private boolean escaped = false;

	public static void main(String[] args) {
		new AdventureGame().play(new Scanner(System.in));
	}

	public AdventureGame() {
		// Build the map: 6 scenes joined by exits
		Scene hallway = new Scene("Hallway", "You wake up in a dark hallway of the CS building. The exit door needs a 3-digit code.");
		Scene library = new Scene("Library", "Dusty shelves. A note on the desk says: \"First digit: answer my riddle.\"");
		Scene serverRoom = new Scene("Server Room", "Fans roar. A screen blinks: \"Second digit: solve 2^5 + 10. The digit is its tens place.\"");
		Scene computerLab = new Scene("Computer Lab", "Upstairs, one monitor is still on: \"Third digit: convert binary 101 to decimal.\"");
		exitDoor = new Scene("Exit Door", "A heavy door with a keypad.");
		Scene outside = new Scene("Outside", "Fresh air! You made it out of the building.");

		hallway.addExit("turn left", library);
		hallway.addExit("turn right", serverRoom);
		hallway.addExit("go forward", exitDoor);
		library.addExit("go upstairs", computerLab);
		exitDoor.addExit("open door", outside);

		library.setPuzzle("I am an odd number. Take away one letter and I become even. What number am I?", '7', 0, "seven", "7");
		serverRoom.setPuzzle("2^5 + 10 = ?", '4', 1, "42");
		computerLab.setPuzzle("Binary 101 in decimal = ?", '5', 2, "5", "five");

		current = hallway;
	}

	public void play(Scanner input) {
		System.out.println("=== Locked in the Lab ===");
		while (!escaped) {
			System.out.println();
			System.out.println("[" + current.getName() + "]  Code: " + code[0] + " " + code[1] + " " + code[2]);
			System.out.println(current.getDescription());

			ArrayList<String> options = options();
			System.out.println("Options: " + String.join(", ", options));
			System.out.print("U: ");
			if (!input.hasNextLine()) {
				break;                                      // input ran out
			}
			String choice = input.nextLine().trim().toLowerCase();
			if (choice.matches("\\d+")) {                   // a number picks that option
				int n = Integer.parseInt(choice) - 1;
				choice = (n >= 0 && n < options.size()) ? options.get(n) : "";
			}

			if (choice.equals("quit")) {
				break;
			} else if (choice.equals("go back") && !history.isEmpty()) {
				current = history.pop();                    // the last scene we came from
			} else if (choice.equals("solve") && current.hasUnsolvedPuzzle()) {
				solve(input);
			} else if (choice.equals("open door") && current == exitDoor) {
				openDoor(input);
			} else if (current.getExits().containsKey(choice)) {
				history.push(current);                      // remember where we were
				current = current.getExits().get(choice);
			} else {
				System.out.println("You can't do that here.");
			}
		}
		System.out.println(escaped ? "You escaped! Thanks for playing." : "Game over.");
	}

	// The options that make sense in the current scene.
	private ArrayList<String> options() {
		ArrayList<String> list = new ArrayList<>();
		for (String exit : current.getExits().keySet()) {
			list.add(exit);
		}
		if (current.hasUnsolvedPuzzle()) {
			list.add("solve");
		}
		if (!history.isEmpty()) {
			list.add("go back");
		}
		list.add("quit");
		return list;
	}

	private void solve(Scanner input) {
		System.out.println(current.getQuestion());
		System.out.print("U: ");
		if (!input.hasNextLine()) {
			return;
		}
		if (current.tryAnswer(input.nextLine())) {
			code[current.getCodeIndex()] = current.getCodeDigit();          // reveal the digit
			System.out.println("Correct! Digit " + (current.getCodeIndex() + 1) + " of the code is " + current.getCodeDigit() + ".");
		} else {
			System.out.println("That's not it. Try again later.");
		}
	}

	// The door opens only if every digit is known and the typed code matches.
	private void openDoor(Scanner input) {
		String real = new String(code);
		if (real.contains("_")) {
			System.out.println("You don't know the whole code yet: " + code[0] + " " + code[1] + " " + code[2]);
			return;
		}
		System.out.print("Enter the code: ");
		if (input.hasNextLine() && input.nextLine().trim().replace(" ", "").equals(real)) {
			history.push(current);
			current = current.getExits().get("open door");
			System.out.println();
			System.out.println("[" + current.getName() + "]");
			System.out.println(current.getDescription());
			escaped = true;
		} else {
			System.out.println("BEEP. Wrong code.");
		}
	}
}
