/*
 * ============================================================================
 *  Lab10.java  (package Main)  -  Iterators over an ArrayList and a Stack
 * ============================================================================
 *  WHAT IT DOES
 *    Fills an ArrayList<String> with "0".."9" and a Stack<Integer> with 0..9,
 *    then walks each collection with an Iterator (hasNext / next).
 *    For the stack it builds a list in POP order (top first), so it prints
 *    9 down to 0, and it puts every item back so the stack is unchanged.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/16 - Week 14 - Iterators with Collections/ArrayList and Stack Iterators - Lab10"
 *    javac -d out src/Main/*.java
 *    java -cp out Main.Lab10
 *
 *  KEY IDEAS
 *    Iterator : an object that remembers a position in a collection.
 *               hasNext() -> is there another item?  next() -> give it and move on.
 *    Why not st.iterator() directly? java.util.Stack extends Vector, so its
 *               own iterator goes BOTTOM to TOP (0..9). The lab wants LIFO
 *               order (top first), so getStackIterator pops into a list.
 *    temp stack: popping reverses the order; pushing everything back from
 *               temp restores the original stack (9 on top again).
 *
 *  BIG-O : printing each collection O(n); getStackIterator O(n) time and
 *          O(n) extra space (list + temp).
 * ============================================================================
 */
package Main;                                             // file lives in src/Main

import java.util.ArrayList;                               // resizable list
import java.util.Iterator;                                // the Iterator interface
import java.util.Stack;                                   // LIFO stack class

public class Lab10{
	public static void main(String[] args){               // entry point
		// TEST PORTION (DO NOT MODIFY!)
		ArrayList<String> alist = new ArrayList<String>();	// Created array list
		Stack<Integer> st = new Stack<Integer>();			// Created stack
		final int n = 10;                                 // number of items to add
		for(int i = 0; i < n; i++){                       // i = 0..9
			alist.add(Integer.toString(i));               // add "0".."9" (as Strings)
			st.push(i);                                   // push 0..9 (autoboxed to Integer); 9 ends on top
		}
		// END TEST...CODE BELOW THIS LINE!
		Iterator<String> alistIterator = alist.iterator(); // iterator object starting before index 0

		while(alistIterator.hasNext()){                   // loop while items remain
			p(alistIterator.next());                      // get the next item and print it: 0 1 2 ... 9
		}

		pn("");                                           // end the line

		Iterator<Integer> stIterator = getStackIterator(st); // iterator in top-to-bottom order

		while(stIterator.hasNext()){
			p(stIterator.next());                         // prints 9 8 7 ... 0
		}

	}

	// Input: a stack. Returns an Iterator that visits items from TOP to BOTTOM.
	// The stack is left exactly as it was.
	public static Iterator<Integer> getStackIterator(Stack<Integer> st){
		ArrayList<Integer> list = new ArrayList<Integer>(); // items in pop order
		Stack<Integer> temp = new Stack<Integer>();         // holds items so we can restore st

		while(!st.isEmpty()){                             // empty the original stack
			int item = st.pop();                          // take the top (9 first)
			list.add(item);                               // record it in order: 9, 8, 7, ...
			temp.push(item);                              // save it (temp ends with 0 on top)
		}

		while(!temp.isEmpty()){                           // move everything back
			st.push(temp.pop());                          // 0 first ... 9 last -> 9 on top again
		}

		return list.iterator();                           // iterator over [9, 8, ..., 0]
	}


	/* Helper method for easy printing on same line */
	public static <E> void p(E item){
		System.out.print(item + " ");
	}

	/* Helper method for easy printing with line return */
	public static <E> void pn(E item){
		System.out.println(item);
	}
}