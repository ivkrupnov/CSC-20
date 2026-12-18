/*
 * IteratorPractice - Lab Practice 13: iterators on a Stack, a Queue and an ArrayList (including
 * it.remove(), a ListIterator going backwards, and the error you get for changing a list while
 * iterating), then the same things with my own MyIterator on MyList.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab13 - Iterators"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main22.IteratorPractice
 */
package Main22;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.Stack;

public class IteratorPractice {
	public static void main(String[] args) {
		// ---------- Stack: its iterator goes bottom to top (the order things were pushed), not pop order ----------
		Stack<Integer> stack = new Stack<>();
		stack.push(10);
		stack.push(20);
		stack.push(30);
		System.out.print("Stack iterator (bottom -> top): ");
		Iterator<Integer> stackIt = stack.iterator();
		while (stackIt.hasNext()) {
			System.out.print(stackIt.next() + " ");                // 10 20 30
		}
		System.out.println("| pop() would give " + stack.peek() + " first");

		// ---------- Queue: front to back ----------
		Queue<String> queue = new LinkedList<>();
		queue.add("first");
		queue.add("second");
		queue.add("third");
		System.out.print("Queue iterator (front -> back): ");
		Iterator<String> queueIt = queue.iterator();
		while (queueIt.hasNext()) {
			System.out.print(queueIt.next() + " ");                // first second third
		}
		System.out.println();

		// ---------- ArrayList: remove the even numbers safely with it.remove() ----------
		ArrayList<Integer> list = new ArrayList<>();
		for (int i = 1; i <= 8; i++) {
			list.add(i);
		}
		Iterator<Integer> listIt = list.iterator();
		while (listIt.hasNext()) {
			if (listIt.next() % 2 == 0) {
				listIt.remove();                                   // removes the one next() just gave
			}
		}
		System.out.println("ArrayList after removing evens: " + list);   // [1, 3, 5, 7]

		// ListIterator can also go backwards and replace values.
		ListIterator<Integer> back = list.listIterator(list.size());     // start after the last element
		System.out.print("Backwards with ListIterator: ");
		while (back.hasPrevious()) {
			int value = back.previous();
			System.out.print(value + " ");                         // 7 5 3 1
			back.set(value * 10);                                  // replace it in the list
		}
		System.out.println("| after set(): " + list);              // [10, 30, 50, 70]

		// Changing the list without the iterator while iterating = ConcurrentModificationException.
		try {
			for (Integer n : list) {                               // for-each uses an iterator inside
				if (n == 30) {
					list.remove(n);                                // wrong way: not it.remove()
				}
			}
		} catch (ConcurrentModificationException e) {
			System.out.println("list.remove() inside a for-each: ConcurrentModificationException");
		}

		// ---------- My own iterator ----------
		System.out.println("\n--- MyList with MyIterator ---");
		MyList<String> names = new MyList<>();
		for (String s : new String[] {"Ana", "Ben", "Cara", "Dev", "Eli"}) {
			names.add(s);
		}

		MyIterator<String> it = names.myIterator();
		System.out.println("next(): " + it.next() + ", next(): " + it.next());   // Ana, Ben
		it.remove();                                               // removes Ben
		System.out.println("after remove(): " + names);            // [Ana, Cara, Dev, Eli]
		try {
			it.remove();                                           // twice in a row is not allowed
		} catch (IllegalStateException e) {
			System.out.println("remove() twice: IllegalStateException");
		}
		System.out.print("forEachRemaining: ");
		it.forEachRemaining(name -> System.out.print(name + " "));  // Cara Dev Eli
		System.out.println();
		try {
			it.next();                                             // nothing left
		} catch (NoSuchElementException e) {
			System.out.println("next() at the end: NoSuchElementException");
		}

		MyIterator<String> stale = names.myIterator();
		names.add("Fay");                                          // the list changed behind its back
		try {
			stale.next();
		} catch (ConcurrentModificationException e) {
			System.out.println("list changed while iterating: ConcurrentModificationException");
		}

		System.out.print("for-each over MyList: ");
		for (String name : names) {                                // works because MyList is Iterable
			System.out.print(name + " ");
		}
		System.out.println();
	}
}
