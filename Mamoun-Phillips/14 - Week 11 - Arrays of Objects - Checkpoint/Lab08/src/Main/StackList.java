package Main;

import java.util.ArrayList;

public class StackList{
	// Fields
	private ArrayList<String> a;		// Declared object
	
	// Constructor
	public StackList(){
		a = new ArrayList<String>();
	}
	
	// Methods
	public void push(String item){
		a.add(item);
	}
	
	public String pop(){
		if(a.isEmpty()) {
			return "Empty";
		}
		return a.remove(a.size() - 1);
	}
	
	public String peek(){
		if(a.isEmpty()) {
			return "Empty";
		}
		return a.get(a.size() - 1);
	}
	
	public boolean isEmpty(){
		return a.isEmpty();
	}
	
	public int size(){
		return a.size();
	}
	
	public void clear(){
		a.clear();
	}
}