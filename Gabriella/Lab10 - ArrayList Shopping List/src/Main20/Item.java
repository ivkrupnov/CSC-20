/*
 * Item - Lab Practice 10: one item on a shopping list: name, quantity, price and id, with getters,
 * setters and toString(). Quantity and price can never be negative. No main() here: run Driver.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab10 - ArrayList Shopping List"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main20.Driver
 */
package Main20;

public class Item {
	private String name;
	private int quantity;
	private double price;                        // price of ONE item
	private int id;

	public Item(String name, int quantity, double price, int id) {
		this.name = name;
		this.id = id;
		setQuantity(quantity);                   // the setters do the "never negative" check
		setPrice(price);
	}

	public String getName() { return name; }
	public int getQuantity() { return quantity; }
	public double getPrice() { return price; }
	public int getId() { return id; }

	public void setName(String name) {
		this.name = name;
	}

	public void setId(int id) {
		this.id = id;
	}

	// A negative quantity is not allowed: it throws an exception instead of being stored.
	public void setQuantity(int quantity) {
		if (quantity < 0) {
			throw new IllegalArgumentException("quantity can't be negative: " + quantity);
		}
		this.quantity = quantity;
	}

	public void setPrice(double price) {
		if (price < 0) {
			throw new IllegalArgumentException("price can't be negative: " + price);
		}
		this.price = price;
	}

	// price * quantity
	public double subtotal() {
		return price * quantity;
	}

	public String toString() {
		return String.format("#%d %s: quantity %d, price $%.2f", id, name, quantity, price);
	}
}
