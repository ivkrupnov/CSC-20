package LinearSearch3D;
import java.util.Scanner;

public class LinearSearch {
	public static void main(String[] args) {
		
		int[][][] nums = {{{11, 12, 13}, {1, 2, 3}}, {{1, 2, 3}, {1, 2, 3}}, {{1, 2, 3}, {1, 2, 3}}};
		Scanner scanner = new Scanner(System.in);
		
		System.out.println("Type the target number you will search for in sample data: ");
		int target = scanner.nextInt();
		scanner.close();
		
		LinearSearch.linSearch(nums, target);

		
	}
	
	
	public static void linSearch(int[][][] numbers, int target) {
		for (int i = 0; i < numbers.length; i++) {
			for (int j = 0; j < numbers[i].length; j++) {
				for (int k = 0; k < numbers[i][j].length; k++) {
	                
					if (numbers[i][j][k] == target) {
						System.out.println(target + " found at [" + i + "][" + j + "][" + k + "]");
						return;    
	                        
					}    
				}    
			}    
		}    

	    System.out.println(target + " not found.");
	    }
}
