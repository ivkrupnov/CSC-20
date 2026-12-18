/*
 * Lab10 - Iterators over an ArrayList and a Stack
 * Fills a list with "0".."9" and a stack with 0..9, then walks each one with an Iterator (hasNext/next).
 * getStackIterator() pops everything into a list (top first, so 9..0) and pushes it all back,
 * so the stack ends up unchanged.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/ArrayList and Stack Iterators - Lab10"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.Lab10
 */

package Main;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

public class Lab10{
	public static void main(String[] args){
		// TEST PORTION (DO NOT MODIFY!)
		ArrayList<String> alist = new ArrayList<String>();	// Created array list
		Stack<Integer> st = new Stack<Integer>();			// Created stack
		final int n = 10;
		for(int i = 0; i < n; i++){
			alist.add(Integer.toString(i));                             // "0".."9" as Strings
			st.push(i);                                                 // 0..9; 9 ends on top
		}
		// END TEST...CODE BELOW THIS LINE!
		Iterator<String> alistIterator = alist.iterator();

		while(alistIterator.hasNext()){                              // any items left?
			p(alistIterator.next());                                    // prints 0 1 2 ... 9
		}

		pn("");

		Iterator<Integer> stIterator = getStackIterator(st);         // top-to-bottom order

		while(stIterator.hasNext()){
			p(stIterator.next());                                       // prints 9 8 7 ... 0
		}

	}

	// Returns an iterator from TOP to BOTTOM and leaves the stack unchanged.
	public static Iterator<Integer> getStackIterator(Stack<Integer> st){
		ArrayList<Integer> list = new ArrayList<Integer>();          // items in pop order
		Stack<Integer> temp = new Stack<Integer>();                  // to put the items back afterwards

		while(!st.isEmpty()){                                        // empty the stack, top first
			int item = st.pop();
			list.add(item);
			temp.push(item);
		}

		while(!temp.isEmpty()){
			st.push(temp.pop());                                        // restore: 9 is on top again
		}

		return list.iterator();                                      // iterator over [9, 8, ..., 0]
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