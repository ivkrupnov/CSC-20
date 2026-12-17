/*
 * ============================================================================
 *  StackList.java  (package Main)  -  A STACK of Strings built on an ArrayList
 * ============================================================================
 *  STACK = LIFO (Last In, First Out). The END of the ArrayList is the TOP.
 *    push  -> a.add(item)               adds at the end          O(1) amortized
 *    pop   -> a.remove(a.size() - 1)    removes the last item    O(1)
 *    peek  -> a.get(a.size() - 1)       reads the last item      O(1)
 *  Using the END as the top is important: removing from the FRONT (index 0)
 *  would shift every element and cost O(n).
 *
 *  Compared with StackInt (Lab05, fixed int[256]): an ArrayList grows by
 *  itself, so this stack never gets "full".
 *
 *  EMPTY STACK: pop() and peek() return the String "Empty" instead of
 *  throwing IndexOutOfBoundsException.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/14 - Week 11 - Arrays of Objects - Checkpoint/ArrayList-Backed String Stack - Lab08"
 *    javac -d out src/Main/*.java
 *    java -cp out Main.Lab08
 * ============================================================================
 */
package Main;                                             // same package as Lab08

import java.util.ArrayList;                               // resizable array from the Java library

public class StackList{
	// Fields
	private ArrayList<String> a;		// Declared object

	// Constructor
	public StackList(){                                   // runs on "new StackList()"
		a = new ArrayList<String>();                      // create the empty list object
	}

	// Methods
	// Put item on top of the stack (end of the list).
	public void push(String item){
		a.add(item);                                      // append to the end
	}

	// Remove and return the top item, or "Empty".
	public String pop(){
		if(a.isEmpty()) {                                 // EDGE CASE: nothing to pop
			return "Empty";
		}
		return a.remove(a.size() - 1);                    // remove(index) returns the removed element
	}

	// Return the top item without removing it, or "Empty".
	public String peek(){
		if(a.isEmpty()) {                                 // EDGE CASE: nothing to look at
			return "Empty";
		}
		return a.get(a.size() - 1);                       // last index = size - 1
	}

	// true when the stack has no items.
	public boolean isEmpty(){
		return a.isEmpty();                               // delegate to ArrayList
	}

	// Number of items on the stack.
	public int size(){
		return a.size();
	}

	// Remove every item.
	public void clear(){
		a.clear();                                        // ArrayList.clear() empties the list
	}
}