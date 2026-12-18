/*
 * LabPractice07 - Lab Practice 7: a pretend web browser built on two stacks.
 * Visit a domain (google.com, nasa.gov, csus.edu; endings like .xyz123 are rejected), go Back and Forward,
 * show the History and Future stacks, Refresh (shows the current site and clears Future) or Delete History.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab07 - Browser History with Stacks"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main17.LabPractice07
 */
package Main17;

import java.util.Scanner;
import java.util.Stack;

public class LabPractice07 {
	// Endings we accept as a "valid" website.
	private static final String[] ENDINGS = {".com", ".edu", ".org", ".gov", ".net", ".io", ".us", ".mil", ".co", ".info", ".dev", ".app", ".ai"};

	private Stack<String> history = new Stack<>();     // pages before the current one (top = the last one)
	private Stack<String> future = new Stack<>();      // pages we went Back from (top = the next one)
	private String current = null;                    // the page on screen, null before the first visit

	public static void main(String[] args) {
		LabPractice07 browser = new LabPractice07();
		Scanner input = new Scanner(System.in);

		while (true) {
			System.out.println("\nCurrent: " + (browser.current == null ? "(none)" : browser.current));
			System.out.println("1. Visit  2. Back  3. Forward  4. Display History  5. Display Future");
			System.out.println("6. Refresh  7. Delete History  0. Quit");
			System.out.print("Choice: ");
			if (!input.hasNextLine()) {
				break;                                     // input ran out
			}
			String choice = input.nextLine().trim();

			if (choice.equals("0")) {
				break;
			} else if (choice.equals("1")) {
				System.out.print("Website: ");
				String site = input.nextLine().trim().toLowerCase();
				if (browser.visit(site)) {
					System.out.println("Visiting " + site);
				} else {
					System.out.println("Rejected: \"" + site + "\" is not a valid website (try google.com).");
				}
			} else if (choice.equals("2")) {
				System.out.println(browser.back() ? "Back to " + browser.current : "No history to go back to.");
			} else if (choice.equals("3")) {
				System.out.println(browser.forward() ? "Forward to " + browser.current : "No future pages.");
			} else if (choice.equals("4")) {
				System.out.println("History (newest first): " + newestFirst(browser.history));
			} else if (choice.equals("5")) {
				System.out.println("Future (next first): " + newestFirst(browser.future));
			} else if (choice.equals("6")) {
				browser.refresh();
			} else if (choice.equals("7")) {
				browser.history.clear();
				System.out.println("History deleted.");
			}
		}
		input.close();
	}

	// True for a name, a dot and a known ending, e.g. "csus.edu" or "www.nasa.gov". No spaces allowed.
	public static boolean isValid(String site) {
		if (site.isEmpty() || site.contains(" ") || site.startsWith(".")) {
			return false;
		}
		for (String ending : ENDINGS) {
			if (site.endsWith(ending) && site.length() > ending.length()) {
				return true;
			}
		}
		return false;
	}

	// Goes to a new site: the old one is pushed onto History, and Future is cleared.
	public boolean visit(String site) {
		if (!isValid(site)) {
			return false;
		}
		if (current != null) {
			history.push(current);                         // so Back can return to it
		}
		current = site;
		future.clear();                                    // a new visit wipes the forward pages
		return true;
	}

	// Back: the current site goes onto Future, the top of History becomes current.
	public boolean back() {
		if (history.isEmpty()) {
			return false;
		}
		future.push(current);
		current = history.pop();
		return true;
	}

	// Forward: the opposite of Back.
	public boolean forward() {
		if (future.isEmpty()) {
			return false;
		}
		history.push(current);
		current = future.pop();
		return true;
	}

	// Shows the current domain and clears the Future stack.
	public void refresh() {
		System.out.println("Refreshed: " + (current == null ? "(no page open)" : current));
		future.clear();
	}

	// A Stack prints bottom-to-top, so this lists it top (newest) first instead.
	private static String newestFirst(Stack<String> stack) {
		StringBuilder sb = new StringBuilder("[");
		for (int i = stack.size() - 1; i >= 0; i--) {
			sb.append(stack.get(i));
			if (i > 0) {
				sb.append(", ");
			}
		}
		return sb.append("]").toString();
	}
}
