/*
 * Exercise2 - Building Java Programs chapter 14 (stacks and queues): stutter() doubles every value
 * in a stack, equals() compares two stacks, and isPalindrome() checks a queue. equals() and
 * isPalindrome() give the stack/queue back unchanged when they finish.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab06 - Stack Adventure Game"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main15.Exercise2
 */
package Main15;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;


public class Exercise2 {

	public static void main(String[] args) {

		Stack<Integer> s = new Stack<Integer>();
		Stack<Integer> s1 = new Stack<Integer>();
		Queue<Integer> queue = new LinkedList<>();

		s.push(3);
		s.push(7);
		s.push(1);
		s.push(14);
		s.push(9);
		s1.push(3);
		s1.push(7);
		s1.push(1);
		s1.push(14);
		s1.push(9);

		queue.add(3);
		queue.add(8);
		queue.add(17);
		queue.add(9);
		queue.add(17);
		queue.add(8);
		queue.add(3);

		System.out.println("equals: " + Exercise2.equals(s, s1));      // true (same values, same order)
		System.out.println("isPalindrome: " + Exercise2.isPalindrome(queue));   // true
		System.out.println("queue after: " + queue);                    // unchanged: [3, 8, 17, 9, 17, 8, 3]

		Exercise2.stutter(s);
		System.out.println("stutter: " + s);                            // [3, 3, 7, 7, 1, 1, 14, 14, 9, 9]
		System.out.println("equals: " + Exercise2.equals(s, s1));      // false (sizes differ now)
	}

	// Replaces every value with two copies of it, keeping the order. Uses a second stack.
	public static void stutter(Stack<Integer> s) {

		Stack<Integer> stemp = new Stack<>();

		while(!s.isEmpty()) {
			stemp.push(s.pop());                     // reverses the order
		}

		while(!stemp.isEmpty()) {
			int i = stemp.pop();                     // back in the original order
			s.push(i);
			s.push(i);
		}
	}

	// True if both stacks hold the same values in the same order. Both stacks are restored afterwards.
	// (Before, it returned 0/1 and left the stacks half-empty when a value did not match.)
	public static boolean equals(Stack<Integer> stack1, Stack<Integer> stack2) {

		if(stack1.size() != stack2.size()) {
			return false;
		}

		Stack<Integer> stack1temp = new Stack<>();
		Stack<Integer> stack2temp = new Stack<>();
		boolean same = true;

		while(!stack1.isEmpty()) {
			int s1 = stack1.pop();
			int s2 = stack2.pop();
			stack1temp.push(s1);                     // keep them so they can go back
			stack2temp.push(s2);

			if(s1 != s2) {
				same = false;
				break;                               // no need to look further
			}
		}

		while(!stack1temp.isEmpty()) {               // put everything back in the same order
			stack1.push(stack1temp.pop());
			stack2.push(stack2temp.pop());
		}

		return same;
	}

	// True if the queue reads the same forwards and backwards. The queue is the same afterwards.
	// A stack gives the values in reverse, so each value is compared with its mirror.
	public static boolean isPalindrome(Queue<Integer> queueNums) {

		int size = queueNums.size();
		Stack<Integer> queuetemp = new Stack<>();

		for (int i = 0; i < size; i++) {            // copy into the stack, cycling the queue
			int n = queueNums.remove();
			queuetemp.push(n);
			queueNums.add(n);
		}

		boolean palindrome = true;
		for (int i = 0; i < size; i++) {            // front of the queue vs top of the stack
			int n = queueNums.remove();
			if (n != queuetemp.pop()) {
				palindrome = false;
			}
			queueNums.add(n);                        // keeps the queue's order
		}
		return palindrome;
	}
}
