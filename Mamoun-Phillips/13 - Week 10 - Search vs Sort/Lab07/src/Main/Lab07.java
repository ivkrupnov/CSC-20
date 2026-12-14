
package Main;

public class Lab07{
	public static void main(String[] args){
		// Do NOT modify this method! This portion is provided just so you can see how I will grade the assignment. 
		int[] a = {9,1,8,2,7,3,6,4,5};
		System.out.println(linearSearch(a, 0));		// This should return false
		System.out.println(linearSearch(a, 3));		// This should return true
		selectionSort(a);							// This should sort the array

		System.out.println(binarySearch(a, 0));		// This should return -1
		System.out.println(binarySearch(a, 3));		// This should return 2 (the index of value 3 once array is sorted)
		// END OF TEST DATA
	}
	
	////////////// DO ALL OF YOUR CODING BELOW THIS LINE! //////////////////////////////////
	
	public static boolean linearSearch(int[] a, int value){
	
		
		if (a == null) {
			return false;
		}
		
		for (int i = 0; i < a.length; i++) {
			if (a[i] == value) {
				return true;
			}
		}
		
		return false;	
	}
	
	public static void selectionSort(int[] a){

		
		int min;
		
		for(int i = 0; i < a.length; i++) {
			min = i;
			
			for(int s = i + 1; s < a.length; s++) {
				if(a[s] < a[min]) {
					min = s;
				}
			}
			
			int temp = a[min];
			a[min] = a[i];
			a[i] = temp;
		}
		
		
	}
	
	public static int binarySearch(int[] a, int value){
		
		
		if(a == null || a.length == 0) {
			return -1;
		}
		
		
		int min = 0;
		int max = a.length -1;
		
		while(min <= max) {
			int midpoint = min + (max - min) / 2;
			
			if (a[midpoint] == value) {
				return midpoint;
			}
			
			else if (a[midpoint] > value) {
				max = midpoint - 1;
			}
			
			else {
				min = midpoint + 1;
			}
		}
		
		
		
		return -1;
	}
}