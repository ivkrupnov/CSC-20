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

Not added yet.
