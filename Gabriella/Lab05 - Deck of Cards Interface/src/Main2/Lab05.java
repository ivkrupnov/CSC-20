/*
 * Lab05 - Lab Practice 5: an interface for a deck of cards (stack, shuffle, draw, drawMultiple),
 * implemented by HigherOrLower, a card game. main() tests each method, then lets you play:
 * guess whether the next card is higher or lower than the one showing.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab05 - Deck of Cards Interface"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main2.Lab05
 */
package Main2;

import java.util.Arrays;
import java.util.Scanner;

public class Lab05 {
	public static void main(String[] args) {
		
		// 1. Build the 52-card deck
		HigherOrLower deck = new HigherOrLower();
		deck.stack();
        System.out.println("--- Deck Created ---");
        System.out.println("Starting deck size: " + deck.getSize() + " cards.");
        System.out.println("Top card: " + deck.peek() + "\n");          // Ace of Hearts (not shuffled yet)
        
        // 2. Shuffle the deck
        System.out.println("Shuffling the deck...");
        deck.shuffle();
        System.out.println();

        // 3. Test drawing a single card: it comes off the top and goes to the bottom
        System.out.println("--- Testing Single Draw ---");
        Card singleCard = deck.draw();
        System.out.println("Card drawn: " + singleCard);
        System.out.println("Bottom card is now: " + deck.bottom());     // the same card
        System.out.println("Cards in deck: " + deck.getSize() + "\n");  // still 52

        // 4. Test drawing multiple cards (returns Card[])
        System.out.println("--- Testing Multiple Draws ---");
        int cardsToDraw = 5;
        System.out.println("Drawing a hand of " + cardsToDraw + " cards...");
        
        Card[] playerHand = deck.drawMultiple(cardsToDraw);
        
        // Print the array contents nicely using Arrays.toString()
        System.out.println("Player's Hand: " + Arrays.toString(playerHand));
        System.out.println("Bottom card is now: " + deck.bottom() + " (the last card of the hand)\n");
        
        // 5. Test the guard: asking for more cards than the deck has
        System.out.println("--- Testing Edge Case (more cards than the deck) ---");
        Card[] bigHand = deck.drawMultiple(60);
        System.out.println("Asked for 60, got " + bigHand.length + " (one of each card)\n");

        // 6. Play the game
        Scanner input = new Scanner(System.in);
        deck.play(input);
        input.close();
	}

}

// What any deck of cards must be able to do; HigherOrLower writes each method.
interface Methods {
	
	void shuffle();

	Card draw();

	Card[] drawMultiple(int num);

	void stack();
}
