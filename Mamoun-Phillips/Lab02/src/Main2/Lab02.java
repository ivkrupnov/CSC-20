package Main2;
import java.util.StringTokenizer;

public class Lab02{
	public static void main(String[] args){
		// My code to dynamically create a small movie database (DO NOT MODIFY OR REMOVE!)
		String[] movies = new String[5];
		movies[0] = "Shawshank Redemption*1994*Tim Robbins*2.36";
		movies[1] = "The Godfather*1972*Al Pacino*2.92";
		movies[2] = "Raging Bull*1980*Robert De Niro*2.15";
		movies[3] = "Million Dollar Baby*2004*Hilary Swank*2.2";
		movies[4] = "Straight Outta Compton*2015*Jason Mitchell*2.45";
		// End of code
		
		// TODO: Write your code to parse the data, and display the data in a meaningful way...
		// (Use the instructions in the hand out to complete the assignment for full credit)
		
		String[] titles = new String[movies.length];
		int[] years = new int[movies.length];
		String[] stars = new String[movies.length];
		float[] runtimes = new float[movies.length];
		
		for(int i = 0; i < movies.length; i++) {
			String raw = movies[i];
			StringTokenizer st = new StringTokenizer(raw, "*");
			
			String title = st.nextToken().trim();
			String year = st.nextToken().trim();
			String star = st.nextToken().trim();
			String runtime = st.nextToken().trim();
			
			titles[i] = title;
			years[i] = Integer.parseInt(year);
			stars[i] = star;
			runtimes[i] = Float.parseFloat(runtime);
			
		}
		
		System.out.println("-----MOVIES-----\n");
		
		for (int i = 0; i < movies.length; i++) {
			System.out.println(titles[i] + "\n");
			
		}
		
		System.out.println("-----YEARS-----\n");
	
		for (int i = 0; i < movies.length; i++) {
			System.out.println(years[i] + "\n");
		}
		
		System.out.println("-----STARS-----\n");
		
		for (int i = 0; i < movies.length; i++) {
			System.out.println(stars[i] + "\n");
		}
		
		System.out.println("-----RUNTIMES-----\n");
		
		for (int i = 0; i < movies.length; i++) {
			System.out.println(runtimes[i] + "\n");
		}
		
		
		
}
}