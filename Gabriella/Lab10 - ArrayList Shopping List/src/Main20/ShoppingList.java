/*
 * ShoppingList - Lab Practice 10: an ArrayList of Items with addItem (two versions), display (in id
 * order), remove, removeQuantity, totalPrice and sortID, plus find(). No main() here: run Driver.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab10 - ArrayList Shopping List"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main20.Driver
 */
package Main20;

import java.util.ArrayList;

public class ShoppingList {
	private ArrayList<Item> items = new ArrayList<>();

	// Adds an item. If one with the same id is already on the list, its quantity goes up instead.
	public void addItem(Item item) {
		Item existing = find(item.getId());
		if (existing != null) {
			existing.setQuantity(existing.getQuantity() + item.getQuantity());
		} else {
			items.add(item);
		}
	}

	// Adds one of a new item (quantity 1).
	public void addItem(String name, double price, int id) {
		addItem(new Item(name, 1, price, id));
	}

	// The item with this id, or null. O(n).
	public Item find(int id) {
		for (Item item : items) {
			if (item.getId() == id) {
				return item;
			}
		}
		return null;
	}

	// Prints every item in id order, then the total.
	public void display() {
		sortID();
		if (items.isEmpty()) {
			System.out.println("  (the list is empty)");
		}
		for (Item item : items) {
			System.out.println("  " + item);
		}
		System.out.printf("  Total: $%.2f%n", totalPrice());
	}

	// Removes the item completely. Returns false if there is no such id.
	public boolean remove(int id) {
		Item item = find(id);
		if (item == null) {
			return false;
		}
		items.remove(item);
		return true;
	}

	// Lowers the item's quantity by 'depreciation'; at 0 (or below) the item is removed.
	public boolean removeQuantity(int id, int depreciation) {
		Item item = find(id);
		if (item == null || depreciation < 0) {
			return false;
		}
		int left = item.getQuantity() - depreciation;
		if (left <= 0) {
			items.remove(item);
		} else {
			item.setQuantity(left);
		}
		return true;
	}

	// Sum of price * quantity for every item.
	public double totalPrice() {
		double total = 0;
		for (Item item : items) {
			total += item.subtotal();
		}
		return total;
	}

	// Sorts by id, smallest first (insertion sort: each item slides left until it's in place). O(n^2).
	public void sortID() {
		for (int i = 1; i < items.size(); i++) {
			Item current = items.get(i);
			int j = i - 1;
			while (j >= 0 && items.get(j).getId() > current.getId()) {
				items.set(j + 1, items.get(j));              // move the bigger id one spot right
				j--;
			}
			items.set(j + 1, current);
		}
	}

	public int size() {
		return items.size();
	}
}
