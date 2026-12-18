/*
 * Driver - Lab Practice 10: tests every ShoppingList method (both addItem versions, display, remove,
 * removeQuantity, totalPrice, sortID) and shows that a negative quantity or price is refused.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab10 - ArrayList Shopping List"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main20.Driver
 */
package Main20;

public class Driver {
	public static void main(String[] args) {
		ShoppingList list = new ShoppingList();

		System.out.println("--- addItem(Item) and addItem(name, price, id), added out of id order ---");
		list.addItem(new Item("Milk", 2, 3.49, 30));
		list.addItem(new Item("Eggs", 1, 4.99, 10));
		list.addItem("Bread", 2.79, 20);                   // quantity 1
		list.addItem(new Item("Apples", 6, 0.75, 40));
		list.addItem("Bread", 2.79, 20);                   // same id again: quantity becomes 2
		list.display();                                    // printed in id order: 10, 20, 30, 40

		System.out.println("\n--- totalPrice() ---");
		System.out.printf("Total: $%.2f%n", list.totalPrice());   // 4.99 + 5.58 + 6.98 + 4.50 = 22.05

		System.out.println("\n--- removeQuantity(40, 2): 6 apples -> 4 ---");
		list.removeQuantity(40, 2);
		list.display();

		System.out.println("\n--- removeQuantity(30, 2): milk drops to 0, so it is removed ---");
		list.removeQuantity(30, 2);
		list.display();

		System.out.println("\n--- remove(10): eggs removed completely; remove(99) finds nothing ---");
		System.out.println("remove(10): " + list.remove(10));    // true
		System.out.println("remove(99): " + list.remove(99));    // false
		list.display();

		System.out.println("\n--- sortID(): add id 5 last, then sort ---");
		list.addItem(new Item("Coffee", 1, 9.99, 5));
		list.sortID();
		list.display();                                    // id 5 now comes first

		System.out.println("\n--- quantity and price can't be negative ---");
		try {
			new Item("Bad", -1, 1.00, 99);
		} catch (IllegalArgumentException e) {
			System.out.println("Refused: " + e.getMessage());
		}
		try {
			list.find(5).setPrice(-2);
		} catch (IllegalArgumentException e) {
			System.out.println("Refused: " + e.getMessage());
		}
	}
}
