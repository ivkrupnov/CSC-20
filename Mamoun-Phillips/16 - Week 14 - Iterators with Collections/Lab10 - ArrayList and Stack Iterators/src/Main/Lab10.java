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
			alist.add(Integer.toString(i));
			st.push(i);
		}
		// END TEST...CODE BELOW THIS LINE!
		Iterator<String> alistIterator = alist.iterator();

		while(alistIterator.hasNext()){
			p(alistIterator.next());
		}

		pn("");

		Iterator<Integer> stIterator = getStackIterator(st);

		while(stIterator.hasNext()){
			p(stIterator.next());
		}
		
	}
	
	public static Iterator<Integer> getStackIterator(Stack<Integer> st){
		ArrayList<Integer> list = new ArrayList<Integer>();
		Stack<Integer> temp = new Stack<Integer>();

		while(!st.isEmpty()){
			int item = st.pop();
			list.add(item);
			temp.push(item);
		}

		while(!temp.isEmpty()){
			st.push(temp.pop());
		}

		return list.iterator();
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