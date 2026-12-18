/*
 * Book - one library book: title, page count, genre, summary, and whether it is available.
 * Used by Library; no main() here: run Library.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab01 - Arrays and Library Books"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.Library
 */
package Main;

public class Book {
	private String title;                       // private fields: only Book's own methods can change them
	private int page_count;
	private String genre;
	private String summary;
	private boolean availability;               // true = on the shelf, false = checked out

	public Book(String title, int page_count, String genre, String summary, boolean availability) {
		this.title = title;                     // this.title = the field, title = the parameter
		this.page_count = page_count;
		this.genre = genre;                     // (was missing, so getGenre() returned null)
		this.summary = summary;
		this.availability = availability;
	}

	// Getters: let other classes read the private fields.
	public String getTitle() {
		return title;
	}

	public int getPageCount() {
		return page_count;
	}

	public String getGenre() {
		return genre;
	}

	public String getSummary() {
		return summary;
	}

	public boolean getAvailability() {
		return availability;
	}

	// Setter: Library uses it when a book is checked out or returned.
	public void setAvailability(boolean availability) {
		this.availability = availability;
	}
}
