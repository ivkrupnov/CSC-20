/*
 * Card - one playing card: a suit and a number (Ace = 1, Jack = 11, Queen = 12, King = 13).
 * No main() here: run Lab05.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab05 - Deck of Cards Interface"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main2.Lab05
 */
package Main2;

public class Card {
	private String suit;                // "Heart", "Spade", "Club" or "Diamond"
	private int number;                 // 1 (Ace) to 13 (King)
	
	
	public Card(String suit, int number) {
		this.suit = suit;
		this.number = number;
	}
	
	public String getCard() {
		return suit + " " + number;     // e.g. "Spade 12"
	}

	// Used when a Card is printed, e.g. inside Arrays.toString(hand) (before this it printed Main2.Card@1b6d3586).
	public String toString() {
		return getCard();
	}
	
}
