/*
 * Lab04 - Lab Practice 4: ChangingArrays implements an interface with set, remove, extend,
 * shorten, size and get on an int array. Prints false, true, 5, -1.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab04 - Interfaces ChangingArrays and Tokenizer"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main12.Lab04
 */
package Main12;

public class Lab04 {
	public static void main(String[] args) {
		
		int arr[] = {2, 3, 4, 5, 6};
		
		ChangingArrays array = new ChangingArrays(arr);   // wraps the array
		
		System.out.println(array.set(5, 5));     // false: index 5 is past the end
		System.out.println(array.remove(2));     // true: index 2 becomes -1
		array.extend(2);                         // 5 -> 7 slots (new ones are 0)
		array.shorten(2);                        // 7 -> 5 slots
		System.out.println(array.size());        // 5
		System.out.println(array.get(2));        // -1 (removed earlier)
		
		
		
	}
}

// The interface lists the methods; ChangingArrays must write every one of them.
interface Methods {
	boolean set(int value, int index);
	boolean remove(int index);
	void extend(int amount);
	void shorten(int amount);
	int size();
	int get(int index);
}
	 
class ChangingArrays implements Methods {
	
	private int[] numbers;
	
	public ChangingArrays(int[] numbers) {
		this.numbers = numbers;
	}

	// Puts value at index; false if the index is out of range.
	@Override
	public boolean set(int value, int index) {
		if(index < 0 || index >= numbers.length ) {
			return false;
		} else {
			numbers[index] = value;
		}
		return true;
	}

	// "Removes" by marking the slot -1; false if the index is out of range.
	@Override
	public boolean remove(int index) {
		if(index < 0 || index >= numbers.length ) {
			return false;
		} else {
			numbers[index] = -1;
		}
		return true;
	}

	// Makes the array 'amount' slots longer: copy into a bigger array, then use it.
	@Override
	public void extend(int amount) {
		int[] newNumbers = new int[numbers.length + amount];
		
		for(int i = 0; i < numbers.length; i++) {
			newNumbers[i] = numbers[i];             // keep the old values
		}
		numbers = newNumbers;                       // (was missing, so the array never grew)
	}

	// Makes the array 'amount' slots shorter. Shortening by its whole length or more leaves {-1}.
	@Override
	public void shorten(int amount) {
		int[] newNums;
		
		if( amount >= numbers.length) {
			newNums = new int[1];
			newNums[0] = -1;
			numbers = newNums;
			
		} else {
			newNums = new int[numbers.length - amount];
			
			for(int i = 0; i < newNums.length; i++) {
				newNums[i] = numbers[i];            // keep the first values
			}
			numbers = newNums;
		}
		
	}

	@Override
	public int size() {                         // how many slots there are
		return numbers.length;
	}

	@Override
	public int get(int index) {                 // the value at index
		return numbers[index];
	}
		
}
