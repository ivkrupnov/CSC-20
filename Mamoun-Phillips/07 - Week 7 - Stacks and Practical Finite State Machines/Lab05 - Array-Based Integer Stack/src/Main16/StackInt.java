/*
 * ============================================================================
 *  StackInt.java  (package Main16)  -  A STACK of ints built on a fixed array
 * ============================================================================
 *  STACK = LIFO (Last In, First Out): the last item pushed is the first popped.
 *  Picture a stack of plates: you add to the top and take from the top.
 *
 *  HOW IT WORKS
 *    a[]  : array of 256 slots that holds the items (index 0 = bottom).
 *    top  : index of the current top item; -1 means the stack is EMPTY.
 *    push : top++, then a[top] = item          (ignored if full, top == 255)
 *    pop  : item = a[top], then top--          (returns -1 if empty)
 *    clear: top = -1 ("lazy" clear - old values stay in the array but are
 *           unreachable, so this is O(1) instead of erasing every slot)
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/07 - Week 7 - Stacks and Practical Finite State Machines/Lab05 - Array-Based Integer Stack"
 *    javac -d out src/Main/*.java src/Main16/*.java
 *    java -cp out Main.Lab05
 *
 *  BIG-O : push, pop, peek, isEmpty, size, clear are all O(1).
 *          toString is O(n) (visits every item).
 *  LIMIT : fixed capacity n = 256. An ArrayList-backed stack (Lab08) grows.
 *
 *  TRACE push(5), push(7), pop()
 *    start top=-1
 *    push(5): top=0, a[0]=5
 *    push(7): top=1, a[1]=7
 *    pop()  : item=a[1]=7, top=0, return 7   (5 is now the top)
 * ============================================================================
 */
package Main16;                                           // this class is in src/Main16

public class StackInt{
	// Fields
	private int[] a;			// Array to hold the stack items behind the scenes
	private int top;			// This is the "top" of the stack
	private final int n = 256;	// This is going to be the fixed size of the stack

	// Constructor
	public StackInt(){                                    // runs on "new StackInt()"
		// TODO: Initialize the private fields (except the final constant "n")

		a = new int[n];                                   // allocate 256 slots (all start as 0)
		top = -1;                                         // -1 = empty stack


	}

	// Methods
	// Adds item on top. If the array is full, the item is silently ignored.
	public void push(int item){
		// TODO: Add the item to the stack based on how stacks are supposed to work

		if(top == n - 1) {                                // FULL: top is already the last index (255)
			return;                                       // do nothing (avoid ArrayIndexOutOfBounds)
		}

		top++;                                            // move top up one slot
		a[top] = item;                                    // store the item there
	}

	// Removes and returns the top item, or -1 if the stack is empty.
	public int pop(){
		// TODO: Remove and return the item at the top of the stack. If stack is empty, return -1

		if(top == -1) {                                   // EDGE CASE: empty
			return -1;
		}
		int item = a[top];                                // remember the top value
		top--;                                            // "remove" it by moving top down
		return item;		// This can be removed but is here to prevent the Java error while testing!
	}

	// Returns the top item WITHOUT removing it, or -1 if empty.
	public int peek(){
		// TODO: Return the item at the top of the stack. If stack is empty, return -1

		if(top == -1) {                                   // EDGE CASE: empty
			return -1;
		}


		return a[top]; 		// This can be removed but is here to prevent the Java error while testing!
	}

	// true if there are no items.
	public boolean isEmpty(){
		// TODO: Return whether the stack is empty (true if empty) or not (false if stack is not empty)

		if(top == -1) {                                   // top at -1 means nothing stored
			return true;
		}
		return false;	// This can be removed but is here to prevent the Java error while testing!
	}

	// Number of items = top + 1 (top is a 0-based index; empty gives -1 + 1 = 0).
	public int size(){
		// TODO: Return how many items are currently in the stack; Return 0 if stack is empty

		return top + 1;		// This can be removed but is here to prevent the Java error while testing!
	}

	// Empties the stack in O(1) by resetting top (lazy evaluation).
	public void clear(){
		// TODO: Find a way to clear access to the stack so it appears empty to the user (Consider "Lazy Evaluation" for efficiency)

		top = -1;                                         // old values remain but can no longer be reached



	}

	// Builds "[0,1,2]" from bottom (index 0) to top. O(n).
	public String toString(){
		// TODO: Return the String with the format of [1,2,3,4] as an example. Have stack items seperated by commas, enclosed inside brackets, and no comma at the end!

		String result = "[";                              // opening bracket

		for(int i = 0; i <= top; i++) {                   // bottom to top (<= because top is a valid index)
			result += a[i];                               // append the number
			if (i != top ) {                              // not the last item?
			  result +=	",";                              // then add a comma separator
			}
		}
		result += "]";                                    // closing bracket
		return result;		// This can be removed but is here to prevent the Java error while testing!
	}
}