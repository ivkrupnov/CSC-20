/*
 * StackList - a stack of Strings built on an ArrayList. The END of the list is the top,
 * so push (add), pop (remove last) and peek (get last) are all O(1); using the front would cost O(n).
 * Unlike StackInt (Lab05) it never gets full, because an ArrayList grows by itself.
 * No main() here: run Lab08.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/ArrayList-Backed String Stack - Lab08"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.Lab08
 */

package Main;

import java.util.ArrayList;                                    // a resizable array

public class StackList{
	// Fields
	private ArrayList<String> a;		// Declared object

	// Constructor
	public StackList(){
		a = new ArrayList<String>();
	}

	// Methods
	// Put item on top of the stack (end of the list).
	public void push(String item){
		a.add(item);
	}

	// Remove and return the top item, or "Empty".
	public String pop(){
		if(a.isEmpty()) {                                            // nothing to pop
			return "Empty";
		}
		return a.remove(a.size() - 1);                               // removes and returns the last item
	}

	// Return the top item without removing it, or "Empty".
	public String peek(){
		if(a.isEmpty()) {                                            // nothing to look at
			return "Empty";
		}
		return a.get(a.size() - 1);                                  // last index = size - 1
	}

	// true when the stack has no items.
	public boolean isEmpty(){
		return a.isEmpty();
	}

	// Number of items on the stack.
	public int size(){
		return a.size();
	}

	// Remove every item.
	public void clear(){
		a.clear();
	}
}