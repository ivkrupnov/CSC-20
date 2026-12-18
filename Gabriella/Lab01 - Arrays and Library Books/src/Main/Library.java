/*
 * Library - Lab Practice 1 additional practice: a shelf (ArrayList) of Book objects.
 * CheckOut() lends a book only if it is available; CheckIn() puts it back. main() runs the test cases.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab01 - Arrays and Library Books"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.Library
 */
package Main;
import java.util.ArrayList;

public class Library {
	public static void main (String[] args) {
		Book book1 = new Book("Harry Potter", 300, "Fantasy", "Good", true);
		Book book2 = new Book("Lord of the Rings", 400, "Fantasy", "Great", false);   // starts checked out
		Book book3 = new Book("Star Wars", 600, "Sci-Fi", "Medium", true);
		Book book4 = new Book("NASA Archives", 200, "Documentary", "Good", false);

		Library lib = new Library();                                                     // empty shelf
		lib.addBook(book1);
		lib.addBook(book2);
		lib.addBook(book3);
		lib.addBook(book4);

		System.out.println("TEST 1: Check out available book");
		lib.CheckOut("Harry Potter");
		// Expected: Book is available for check out.
		// Harry Potter should now have availability = false

		System.out.println("\nTEST 2: Check out book that is already unavailable");
		lib.CheckOut("Lord of the Rings");
		// Expected: Book is not available for check out.

		System.out.println("\nTEST 3: Check in unavailable book");
		lib.CheckIn("Lord of the Rings");
		// Expected: Lord of the Rings should now have availability = true

		System.out.println("\nTEST 4: Check out Lord of the Rings after returning it");
		lib.CheckOut("Lord of the Rings");
		// Expected: Book is available for check out.

		System.out.println("\nTEST 5: Check out incorrect title");
		lib.CheckOut("Minecraft");
		// Expected: Book is not found.

		System.out.println("\nTEST 6: Check in incorrect title");
		lib.CheckIn("Batman");
		// Expected: Book is not found.
	}

	private ArrayList<Book> books;                                // the "shelf"

	public Library() {
		books = new ArrayList<Book>();
	}

	public void addBook(Book b) {
		books.add(b);
	}

	// Return a book: find it by title and mark it available again. O(n).
	public void CheckIn(String BookTitle) {
		boolean found = false;

		for(int i = 0; i < books.size(); i++) {                  // linear search by title
			if (books.get(i).getTitle().equals(BookTitle)) {     // equals() compares the text
				books.get(i).setAvailability(true);
				found = true;
				System.out.println("Thanks for bringing " + BookTitle + " back.");
			}

		}

		if (found == false) {
			System.out.println(BookTitle + " is not found.");
		}
	}

	// Lend a book: only if it is on the shelf; a checked-out book must be returned first. O(n).
	public void CheckOut(String BookTitle) {
		boolean found = false;

		for(int i = 0; i < books.size(); i++) {
			if (books.get(i).getTitle().equals(BookTitle)) {
				found = true;                                     // the title exists (fixes "not found" printing for a checked-out book)
				if (books.get(i).getAvailability() == true) {
					books.get(i).setAvailability(false);        // now checked out
					System.out.println("Thanks for check out " + BookTitle);
				} else {
					System.out.println(BookTitle + " is not available for check out.");
				}
			}
		}
		if (found == false) {
			System.out.println(BookTitle + " is not found.");
		}

	}
}
