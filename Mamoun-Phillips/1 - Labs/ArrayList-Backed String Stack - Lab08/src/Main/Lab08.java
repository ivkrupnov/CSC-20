/*
 * Main tester file for your use (DO NOT MODIFY THIS!)
 *
 * Lab08 - tester for StackList. Each line's comment shows what it prints or what the stack holds.
 *
 * Run (from the CSC-20 folder):
 *   cd "Mamoun-Phillips/1 - Labs/ArrayList-Backed String Stack - Lab08"
 *   javac -d out src/Main/*.java
 *   java -cp out Main.Lab08
 */

package Main;                                                  // same package as StackList, so no import

public class Lab08{
	public static void main(String[] args){
		// TESTS ONLY! DO NOT MODIFY!
		StackList sl = new StackList();                   // new empty stack object
		p(sl.pop());                                      // "Empty"
		p(sl.peek());                                     // "Empty"
		sl.push("Test string one");                       // stack: [one]
		p(sl.peek());                                     // "Test string one"
		p(sl.size());                                     // 1
		p(sl.isEmpty());                                  // false
		sl.push("Test string two");                       // stack: [one, two]
		sl.push("Test string three");                     // stack: [one, two, three]
		p(sl.pop());                                      // "Test string three" -> stack: [one, two]
		p(sl.size());                                     // 2
		p(sl.isEmpty());                                  // false
		sl.clear();                                       // stack: []
		p(sl.isEmpty());                                  // true
		// END OF TESTS.
	}

	/* Helper method for easy displaying of text to console */
	public static <E> void p(E item){
		System.out.println(item);
	}
}