package Main;

//Binary Search only works on sorted arrays

public class BinarySearch {
	public static void main(String[] args) {
		
		int[] a = {0, 1, 2, 3, 4, 5, 6, 7, 8, 9};
		System.out.println(binarySearch(a, 0));
		System.out.println(binarySearch(a, 3));
		System.out.println(binarySearch(a, 10));
		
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
