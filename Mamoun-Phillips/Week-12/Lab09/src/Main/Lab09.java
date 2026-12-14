package Main;

public class Lab09{
	public static void main(String[] args){
		// My tests (DO NOT MODIFY!)
		int[] a = {3,2,6,4,15,7,9,8,6};
		p(recurseSum(a));				// Sum should be 60
		p(recurseMax(a));				// Max should be 15
		// End of tests!
	}
	
	// Recursive methods below here...
	public static int recurseSum(int[] a){
		// TODO: This is the wrapper method. You must complete this AND implement helper method
		
		return recurseSum(a, 0);
	}
	
	private static int recurseSum(int[] a, int index) {
		
		if (index == a.length) {
			return 0;
		}
		
		return a[index] + recurseSum(a, index + 1);
	}
	
	public static int recurseMax(int[] a){
		// TODO: This is the wrapper method. You must complete this AND implement helper method
		
		return recurseMax(a, 0);
	}
	
	private static int recurseMax(int[] a, int index) {
		if (index == a.length -1) {
			return a[index];
		}
		
		int max = recurseMax(a, index + 1);
		
		if(a[index] > max) {
			return a[index];
		}
		
		return max;
	}
	
	// End recursive methods
	
	/* Method to make printing text easy */
	public static <E> void p(E item){
		System.out.println(item);
	}
}