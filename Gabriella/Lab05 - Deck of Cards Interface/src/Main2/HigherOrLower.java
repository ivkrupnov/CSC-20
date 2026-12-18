/*
 * HigherOrLower - the card game for Lab Practice 5. It implements the deck interface with an array of
 * 52 Cards (index 0 = top): draw() takes the top card and moves it to the bottom, so the deck never
 * runs out. play() shows a card and you guess if the next one is higher or lower. No main() here: run Lab05.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab05 - Deck of Cards Interface"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main2.Lab05
 */
package Main2;

import java.util.Random;
import java.util.Scanner;

public class HigherOrLower implements Methods {
	private static final String[] SUITS = {"Heart", "Spade", "Club", "Diamond"};

	private Card[] deck = new Card[52];           // deck[0] is the top card
	private Random random = new Random();

	// Fills the deck in order: Ace to King for each suit, so no two cards are alike.
	@Override
	public void stack() {
		int index = 0;
		for (String suit : SUITS) {
			for (int number = 1; number <= 13; number++) {
				deck[index] = new Card(suit, number);
				index++;
			}
		}
	}

	// Random order (Fisher-Yates): swap each spot with a random spot at or before it.
	@Override
	public void shuffle() {
		for (int i = deck.length - 1; i > 0; i--) {
			int j = random.nextInt(i + 1);               // 0..i
			Card temp = deck[i];
			deck[i] = deck[j];
			deck[j] = temp;
		}
	}

	// Takes the top card (index 0), shifts the rest left and puts that card at the end. O(n).
	@Override
	public Card draw() {
		Card top = deck[0];
		for (int i = 0; i < deck.length - 1; i++) {
			deck[i] = deck[i + 1];                       // shift left by one
		}
		deck[deck.length - 1] = top;                     // the drawn card goes to the bottom
		return top;
	}

	// Draws num cards in a row. Each one goes to the bottom, so they return to the deck in the
	// order they came out, from the end. At most 52 (one of each card).
	@Override
	public Card[] drawMultiple(int num) {
		int count = Math.max(0, Math.min(num, deck.length));
		Card[] hand = new Card[count];
		for (int i = 0; i < count; i++) {
			hand[i] = draw();
		}
		return hand;
	}

	public int getSize() {
		return deck.length;
	}

	public Card peek() {
		return deck[0];
	}

	public Card bottom() {
		return deck[deck.length - 1];
	}

	// The game: a card is shown; guess (h)igher or (l)ower for the next one. A tie counts as a pass.
	// One wrong guess ends the game. Ace is low (1), King is high (13).
	public void play(Scanner input) {
		stack();
		shuffle();
		int score = 0;
		Card current = draw();
		System.out.println("=== Higher or Lower ===  (Ace = 1 ... King = 13; type h, l or q)");

		for (int turn = 1; turn < deck.length; turn++) {         // at most 51 guesses
			System.out.print("Card: " + current + ". Next one (h)igher or (l)ower? ");
			if (!input.hasNextLine()) {
				System.out.println();
				break;                                           // no more input
			}
			String guess = input.nextLine().trim().toLowerCase();
			if (guess.startsWith("q")) {
				break;
			}
			if (!guess.startsWith("h") && !guess.startsWith("l")) {
				System.out.println("Type h or l.");
				turn--;                                          // that one did not count
				continue;
			}

			Card next = draw();
			System.out.println("It was the " + next + ".");
			if (next.getNumber() == current.getNumber()) {
				System.out.println("Same number: a pass.");
			} else if ((next.getNumber() > current.getNumber()) == guess.startsWith("h")) {
				score++;
				System.out.println("Correct! Score: " + score);
			} else {
				System.out.println("Wrong. Game over.");
				break;
			}
			current = next;
		}
		System.out.println("Final score: " + score);
	}
}
