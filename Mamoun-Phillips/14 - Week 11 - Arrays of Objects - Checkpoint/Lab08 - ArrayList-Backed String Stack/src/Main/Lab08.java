// Main tester file for your use (DO NOT MODIFY THIS!)

/*
 * ============================================================================
 *  Lab08.java  (package Main)  -  Tester for the ArrayList-backed StackList
 * ============================================================================
 *  HOW TO RUN IN VS CODE
 *    1. File > Open Folder... and pick "Lab08 - ArrayList-Backed String Stack".
 *    2. Open src/Main/Lab08.java and click "Run" above main().
 *
 *  HOW TO RUN IN A TERMINAL
 *    cd "Lab08 - ArrayList-Backed String Stack/src"
 *    javac Main/Lab08.java Main/StackList.java
 *    java Main.Lab08
 *
 *  EXPECTED OUTPUT (one per line)
 *    Empty                <- pop on an empty stack
 *    Empty                <- peek on an empty stack
 *    Test string one      <- peek after one push
 *    1                    <- size
 *    false                <- isEmpty
 *    Test string three    <- pop returns the LAST pushed (LIFO)
 *    2                    <- size after the pop ("one" and "two" are left)
 *    false
 *    true                 <- after clear()
 * ============================================================================
 */
package Main;                                             // same package as StackList, so no import needed

public class Lab08{
	public static void main(String[] args){               // entry point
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