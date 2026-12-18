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

Not added yet.
