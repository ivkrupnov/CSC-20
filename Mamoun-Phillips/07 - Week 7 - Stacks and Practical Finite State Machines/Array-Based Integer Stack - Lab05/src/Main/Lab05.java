/* This is my test file. Do NOT submit this file with your code. I include this so you can see how I will grade submission. */

/*
 * ============================================================================
 *  Lab05.java  (package Main)  -  Tester for the array-based StackInt
 * ============================================================================
 *  WHAT IT DOES
 *    Creates a StackInt (from package Main16), pushes 0..9, and prints the
 *    results of isEmpty / peek / size / pop / toString / clear.
 *
 *  TERMINAL (from the CSC-20 folder):
 *    cd "Mamoun-Phillips/07 - Week 7 - Stacks and Practical Finite State Machines/Array-Based Integer Stack - Lab05"
 *    javac -d out src/Main/*.java src/Main16/*.java
 *    java -cp out Main.Lab05
 *
 *  EXPECTED OUTPUT (one value per line)
 *    true, -1, 0, [0,1,2,3,4,5,6,7,8,9], false, 9, 10,
 *    Popped 9 from stack..., [0,1,2,3,4,5,6,7,8], true
 * ============================================================================
 */
package Main;                                             // this tester is in src/Main

import Main16.StackInt;                                   // use the StackInt class from the other package

public class Lab05{
	public static void main(String[] args){               // entry point
		StackInt st = new StackInt();                     // create the stack object (empty, top = -1)
		p(st.isEmpty());			// This should be true
		p(st.peek());				// This should be -1
		p(st.size());				// This should be 0
		for(int i = 0; i < 10; i++)                       // loop 10 times: i = 0..9
			st.push(i); 			// This adds 10 items to the stack
		p(st.toString());			// This should be [0,1,2,3,4,5,6,7,8,9]
		p(st.isEmpty());			// This should be false
		p(st.peek());				// This should be 9
		p(st.size());				// This should be 10
		p("Popped " + st.pop() + " from stack...");	// This should be "Popped 9 from stack..."
		p(st.toString());			// This should be [0,1,2,3,4,5,6,7,8]
		st.clear(); 				// This should clear the stack...
		p(st.isEmpty());			// This should be true
	}

	// Generic print helper: prints any type.
	public static <E> void p(E s){
		System.out.println(s);
	}
}