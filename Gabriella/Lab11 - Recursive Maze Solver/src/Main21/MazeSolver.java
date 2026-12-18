/*
 * MazeSolver - Lab Practice 11: solves the 10x10 maze in maze.png with recursion and backtracking.
 * Walls are -1 and open squares 0; the start is [1,1] and the exit [8,8] ([row, column]).
 * From each square it tries East, South, West, North, marks the square it leaves as -1 so it never
 * walks there again, and steps back when it hits a dead end. Prints every step, the path as letters
 * (E, S, W, N) and the maze with the path drawn on it.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab11 - Recursive Maze Solver"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main21.MazeSolver
 */
package Main21;

public class MazeSolver {
	// The maze from maze.png: dark gray = -1 (wall), everything else = 0.
	private static final int[][] MAZE = {
		{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1},
		{-1,  0,  0,  0, -1,  0,  0,  0,  0, -1},    // [1,1] = start (green)
		{-1,  0, -1,  0, -1,  0, -1,  0,  0, -1},
		{-1,  0, -1, -1, -1, -1, -1, -1,  0, -1},
		{-1,  0,  0,  0,  0,  0,  0, -1,  0, -1},
		{-1,  0, -1,  0, -1, -1, -1, -1,  0, -1},
		{-1,  0, -1,  0,  0,  0,  0,  0,  0, -1},
		{-1,  0, -1, -1, -1,  0, -1, -1,  0, -1},
		{-1,  0,  0,  0, -1,  0,  0, -1,  0, -1},    // [8,8] = exit (red)
		{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1},
	};
	private static final int END_ROW = 8, END_COL = 8;

	// The four moves, in the order they are tried: East, South, West, North.
	private static final char[] LETTERS = {'E', 'S', 'W', 'N'};
	private static final String[] NAMES = {"East", "South", "West", "North"};
	private static final int[] D_ROW = {0, 1, 0, -1};
	private static final int[] D_COL = {1, 0, -1, 0};

	private int[][] maze;                       // working copy: squares get marked -1 as we walk
	private String path = "";                   // the answer, set when the exit is reached

	public static void main(String[] args) {
		MazeSolver solver = new MazeSolver();
		if (solver.solve(1, 1, "")) {
			System.out.println("\nPath from [1,1] to [8,8]: " + solver.path + "  (" + solver.path.length() + " steps)");
			solver.printMaze();
		} else {
			System.out.println("\nNo path to the exit.");
		}
	}

	public MazeSolver() {
		maze = new int[MAZE.length][];
		for (int r = 0; r < MAZE.length; r++) {
			maze[r] = MAZE[r].clone();          // copy, so the original stays clean for drawing
		}
	}

	// Tries to reach the exit from [row, col]; 'soFar' is the letters walked to get here.
	// Returns true once the exit is found (and stops searching); false means "dead end, step back".
	public boolean solve(int row, int col, String soFar) {
		if (row == END_ROW && col == END_COL) {
			System.out.println("Reached the exit at " + row + "," + col + "!");
			path = soFar;
			return true;                         // base case: we're out
		}
		maze[row][col] = -1;                     // mark this square so we never walk back onto it

		for (int d = 0; d < 4; d++) {
			int nextRow = row + D_ROW[d];
			int nextCol = col + D_COL[d];
			if (maze[nextRow][nextCol] == 0) {   // open and not walked yet (the border is all walls)
				System.out.println("From " + row + "," + col + " went " + NAMES[d] + " ([" + nextRow + "," + nextCol
						+ "], str + '" + LETTERS[d] + "') [" + row + "," + col + "] marked -1");
				if (solve(nextRow, nextCol, soFar + LETTERS[d])) {
					return true;                 // that way led to the exit
				}
			} else {
				System.out.println("From " + row + "," + col + " check " + NAMES[d] + ": cannot go");
			}
		}
		System.out.println("Return to previous check");   // all 4 failed: back up one step
		return false;
	}

	// Draws the maze: # = wall, S = start, X = exit, * = the path, . = open square not on the path.
	public void printMaze() {
		char[][] picture = new char[MAZE.length][MAZE[0].length];
		for (int r = 0; r < MAZE.length; r++) {
			for (int c = 0; c < MAZE[r].length; c++) {
				picture[r][c] = MAZE[r][c] == -1 ? '#' : '.';
			}
		}
		int r = 1, c = 1;
		for (char step : path.toCharArray()) {  // follow the letters from the start
			int d = new String(LETTERS).indexOf(step);
			r += D_ROW[d];
			c += D_COL[d];
			picture[r][c] = '*';
		}
		picture[1][1] = 'S';
		picture[END_ROW][END_COL] = 'X';
		for (char[] line : picture) {
			StringBuilder sb = new StringBuilder();
			for (char ch : line) {
				sb.append(ch).append(' ');
			}
			System.out.println(sb.toString().trim());
		}
	}
}
