/*
 * StackInt - a stack of ints stored in a fixed array of 256 slots (LIFO: last in, first out).
 * 'top' is the index of the top item; -1 means empty. push: top++ then store; pop: read then top--.
 * clear() just sets top = -1 (lazy clear). Every method is O(1) except toString(), which is O(n).
 * No main() here: run Lab05.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/Array-Based Integer Stack - Lab05"
 *   javac -d out src/Main/*.java src/Main16/*.java
 *   java -cp out Main.Lab05
 */

package Main16;

public class StackInt{
	// Fields
	private int[] a;			// Array to hold the stack items behind the scenes
	private int top;			// This is the "top" of the stack
	private final int n = 256;	// This is going to be the fixed size of the stack

	// Constructor
	public StackInt(){
		// TODO: Initialize the private fields (except the final constant "n")

		a = new int[n];                                              // 256 slots
		top = -1;                                                    // -1 = empty


	}

	// Methods
	// Adds item on top. If the array is full, the item is silently ignored.
	public void push(int item){
		// TODO: Add the item to the stack based on how stacks are supposed to work

		if(top == n - 1) {                                           // full: ignore the push
			return;
		}

		top++;                                                       // move up, then store
		a[top] = item;
	}

	// Removes and returns the top item, or -1 if the stack is empty.
	public int pop(){
		// TODO: Remove and return the item at the top of the stack. If stack is empty, return -1

		if(top == -1) {                                              // empty
			return -1;
		}
		int item = a[top];
		top--;                                                       // "remove" it by moving top down
		return item;		// This can be removed but is here to prevent the Java error while testing!
	}

	// Returns the top item WITHOUT removing it, or -1 if empty.
	public int peek(){
		// TODO: Return the item at the top of the stack. If stack is empty, return -1

		if(top == -1) {                                              // empty
			return -1;
		}


		return a[top]; 		// This can be removed but is here to prevent the Java error while testing!
	}

	// true if there are no items.
	public boolean isEmpty(){
		// TODO: Return whether the stack is empty (true if empty) or not (false if stack is not empty)

		if(top == -1) {                                              // nothing stored
			return true;
		}
		return false;	// This can be removed but is here to prevent the Java error while testing!
	}

	// Number of items = top + 1 (empty: -1 + 1 = 0).
	public int size(){
		// TODO: Return how many items are currently in the stack; Return 0 if stack is empty

		return top + 1;		// This can be removed but is here to prevent the Java error while testing!
	}

	// Empties the stack in O(1) by resetting top (lazy evaluation).
	public void clear(){
		// TODO: Find a way to clear access to the stack so it appears empty to the user (Consider "Lazy Evaluation" for efficiency)

		top = -1;                                                    // old values stay but can no longer be reached



	}

	// Builds "[0,1,2]" from bottom (index 0) to top. O(n).
	public String toString(){
		// TODO: Return the String with the format of [1,2,3,4] as an example. Have stack items seperated by commas, enclosed inside brackets, and no comma at the end!

		String result = "[";

		for(int i = 0; i <= top; i++) {                              // bottom to top
			result += a[i];
			if (i != top ) {                                            // comma between items, not after the last
			  result +=	",";
			}
		}
		result += "]";
		return result;		// This can be removed but is here to prevent the Java error while testing!
	}
}