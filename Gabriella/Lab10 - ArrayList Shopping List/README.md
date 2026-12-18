# Lab Practice 10 - ArrayLists

## Resources

- [Building Java Programs lab: Chapter 10, ArrayLists](https://www.buildingjavaprograms.com/labs/6ed/ch10-arraylists.html)

## Instructions

Create a class that represents a basic **Item**. It should have the attributes: name (String), quantity (int), price (double), and id (int). It should have getter/setter methods for each attribute as needed. It should also have a `toString` method that prints out each attribute.

Quantity and price should never be negative.

Create another class called **ShoppingList**. ShoppingList should contain an `ArrayList` of type `Item` as a variable. It should have the following methods:

- `addItem(Item)`
- `addItem(name, price, id)`
- `display()`: prints out items in ID order.
- `remove(id)`: removes an item completely.
- `removeQuantity(id, depreciation)`: decreases the quantity of an item by the given amount. If the quantity of the item becomes 0, remove the item.
- `totalPrice()`: should calculate the total price of the shopping list's collective items.
- `sortID()`: sorts the list by the id number.

You may add helper methods as needed. You may also include additional methods to better represent a shopping list.

You should create a **Driver** class that utilizes and tests each of the created methods of the ShoppingList class.

## Code

| File | What it does |
| --- | --- |
| [`Main20/Driver.java`](src/Main20/Driver.java) | Lab Practice 10: tests every ShoppingList method (both addItem versions, display, remove, removeQuantity, totalPrice, sortID) and shows that a negative quantity or price is refused. |
| [`Main20/Item.java`](src/Main20/Item.java) | Lab Practice 10: one item on a shopping list: name, quantity, price and id, with getters, setters and toString(). Quantity and price can never be negative. No main() here: run Driver. |
| [`Main20/ShoppingList.java`](src/Main20/ShoppingList.java) | Lab Practice 10: an ArrayList of Items with addItem (two versions), display (in id order), remove, removeQuantity, totalPrice and sortID, plus find(). No main() here: run Driver. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab10 - ArrayList Shopping List"
javac -d out $(find src -name "*.java")
java -cp out Main20.Driver
```
<!-- vscode-run:end -->
