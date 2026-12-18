# Lab Practice 5 - Deck of Cards Interface

## Resources

- Java interfaces, arrays of objects, `java.util.Random`

## Instructions

Create an interface that implements methods related to a deck of cards. Some methods you must include are:

```java
void shuffle();
Card draw();
Card[] drawMultiple(int num);
void stack();
```

- **shuffle:** shuffles the deck of cards in a random order. It returns nothing.
- **draw:** draws the Card Object at the top of the deck (index 0) and returns it. Should shift elements in the deck to the left such that the drawn Card is placed at the end of the deck.
- **drawMultiple:** returns an array of Card Objects as specified by the int given. These cards should be returned to the deck in the order they came in but from the end.
- **stack:** fills the deck with Cards. No one Card should be alike.

The `Card` class should have the two variables: `suit` and `number`. Ace, Jack, Queen, and King are 1, 11, 12, 13 respectively.

Implement the interface you created into a Class that represents some card game. You may choose which one. It may be single player or multiplayer.

## Code

| File | What it does |
| --- | --- |
| [`Main2/Card.java`](src/Main2/Card.java) | One playing card: a suit and a number (Ace = 1, Jack = 11, Queen = 12, King = 13). No main() here: run Lab05. |
| [`Main2/HigherOrLower.java`](src/Main2/HigherOrLower.java) | The card game for Lab Practice 5. It implements the deck interface with an array of 52 Cards (index 0 = top): draw() takes the top card and moves it to the bottom, so the deck never runs out. play() shows a card and you guess if the next one is higher or lower. No main() here: run Lab05. |
| [`Main2/Lab05.java`](src/Main2/Lab05.java) | Lab Practice 5: an interface for a deck of cards (stack, shuffle, draw, drawMultiple), implemented by HigherOrLower, a card game. main() tests each method, then lets you play: guess whether the next card is higher or lower than the one showing. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab05 - Deck of Cards Interface"
javac -d out $(find src -name "*.java")
java -cp out Main2.Lab05
```
<!-- vscode-run:end -->
