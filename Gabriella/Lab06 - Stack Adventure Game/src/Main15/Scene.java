/*
 * Scene - one place (node) in the adventure game: a name, a description, the exits to other scenes,
 * and an optional puzzle that reveals one digit of the exit code. No main() here: run AdventureGame.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab06 - Stack Adventure Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main15.AdventureGame
 */
package Main15;

import java.util.LinkedHashMap;

public class Scene {
	private String name;
	private String description;
	private LinkedHashMap<String, Scene> exits = new LinkedHashMap<>();   // option text -> scene (keeps order)

	// Puzzle (optional): solving it reveals codeDigit at position codeIndex.
	private String question;
	private String[] answers;                     // every accepted answer, lower case
	private char codeDigit;
	private int codeIndex;
	private boolean solved = false;

	public Scene(String name, String description) {
		this.name = name;
		this.description = description;
	}

	public void addExit(String option, Scene to) {
		exits.put(option, to);
	}

	public void setPuzzle(String question, char codeDigit, int codeIndex, String... answers) {
		this.question = question;
		this.codeDigit = codeDigit;
		this.codeIndex = codeIndex;
		this.answers = answers;
	}

	public boolean hasUnsolvedPuzzle() {
		return question != null && !solved;
	}

	// True (and the puzzle is marked solved) if the answer matches, ignoring case and spaces.
	public boolean tryAnswer(String answer) {
		for (String a : answers) {
			if (a.equalsIgnoreCase(answer.trim())) {
				solved = true;
				return true;
			}
		}
		return false;
	}

	public String getName() { return name; }
	public String getDescription() { return description; }
	public LinkedHashMap<String, Scene> getExits() { return exits; }
	public String getQuestion() { return question; }
	public char getCodeDigit() { return codeDigit; }
	public int getCodeIndex() { return codeIndex; }
}
