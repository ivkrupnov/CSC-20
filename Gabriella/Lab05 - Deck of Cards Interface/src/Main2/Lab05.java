/*
 * Lab05 - Lab Practice 5: Deck implements the card-deck interface (stack, shuffle, draw,
 * drawMultiple); main() builds the deck, shuffles it and draws from it.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab05 - Deck of Cards Interface"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main2.Lab05
 */
package Main2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Lab05 {
	public static void main(String[] args) {
		
		// 1. Build the 52-card deck
		Deck deck = new Deck();
		deck.stack();
        System.out.println("--- Deck Created ---");
        System.out.println("Starting deck size: " + deck.getSize() + " cards.\n");
        
        // 2. Shuffle the deck
        System.out.println("Shuffling the deck...");
        deck.shuffle();
        System.out.println();

        // 3. Test drawing a single card
        System.out.println("--- Testing Single Draw ---");
        Card singleCard = deck.draw();
        System.out.println("Card drawn: " + singleCard.getCard());
        System.out.println("Cards remaining: " + deck.getSize() + "\n");

        // 4. Test drawing multiple cards (returns Card[])
        System.out.println("--- Testing Multiple Draws ---");
        int cardsToDraw = 5;
        System.out.println("Drawing a hand of " + cardsToDraw + " cards...");
        
        Card[] playerHand = deck.drawMultiple(cardsToDraw);
        
        // Print the array contents nicely using Arrays.toString()
        System.out.println("Player's Hand: " + Arrays.toString(playerHand));
        System.out.println("Cards remaining in deck: " + deck.getSize() + "\n");
        
        // 5. Test safety guard (Trying to draw more cards than remaining)
        System.out.println("--- Testing Edge Case (Empty Deck Guard) ---");
        System.out.println("Attempting to draw 60 cards from a " + deck.getSize() + "-card deck...");
        Card[] dynamicHand = deck.drawMultiple(60);
        System.out.println("Actual array size returned: " + dynamicHand.length);
        System.out.println("Cards left in deck now: " + deck.getSize());
		
		
	}

}

// What any deck of cards must be able to do; Deck writes each method.
interface Methods {
	
	void shuffle();

	Card draw();

	Card[] drawMultiple(int num);

	void stack();
}

class Deck implements Methods {
	
	private ArrayList<Card> cards;      // the top of the deck is the end of the list
	
	public Deck() { 
		cards = new ArrayList<>(); 
	}
	
	// Random order.
	@Override
	public void shuffle() {
		Collections.shuffle(cards);
		
	}

	// Takes the top card off the deck; null if the deck is empty.
	@Override
	public Card draw() {
		
		if (cards.isEmpty()) {
            return null; 
        }
		
		return cards.remove(cards.size() - 1);
	}

	// Takes num cards, or every card left if there are fewer.
	@Override
	public Card[] drawMultiple(int num) {
		
		int drawCount = Math.min(num, cards.size());   // never more than the deck has
		Card[] hand = new Card[drawCount];
		for(int i = 0; i < drawCount; i ++) {
			hand[i] = cards.remove(cards.size() - 1);
			
		}
		return hand;
	}

	// Fills the deck in order: 13 cards (Ace to King) for each of the 4 suits.
	@Override
	public void stack() {
		
		String suit = "";
		
		for(int i = 0; i < 4; i++) {               // i picks the suit
			for(int k = 0; k < 13; k++) {
				switch (i) {
					case 0:
						suit = "Heart";
						break;
					case 1:
						suit = "Spade";
						break;
					case 2:
						suit = "Club";
						break;
					case 3:
						suit = "Diamond";
						break;
				}
				
				Card card = new Card(suit, k + 1);     // k is 0..12, the card number 1..13
				cards.add(card);
			}
		}
		
	}
	
	public int getSize() {
        return cards.size();
    }
	
}