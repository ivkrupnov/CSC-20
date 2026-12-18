/*
 * Practice1 - Additional Lab Practice 4: a tokenizer written without StringTokenizer
 * (setDelimiter, tokenizer, nextToken). Prints the delimiter, then Aba, rac, ada, bra and an empty line
 * (no tokens left).
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab04 - Interfaces ChangingArrays and Tokenizer"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out Main.Practice1
 */
package Main;

import java.util.regex.Pattern;

public class Practice1 {
	public static void main(String[] args) {
		
		Implementer test = new Implementer();     // the class that implements the interface
		
		test.setDelimiter(" ");
		System.out.println(test.getDelimiter());
		test.tokenizer("Aba rac ada bra");        // splits the text into 4 tokens
		System.out.println(test.nextToken());
		System.out.println(test.nextToken());
		System.out.println(test.nextToken());
		System.out.println(test.nextToken());
		System.out.println(test.nextToken());     // "": no tokens left
		
	}

}


// What any tokenizer must be able to do.
interface Methods {
	
	void setDelimiter(String delimiter); 

	String getDelimiter();

	String nextToken();

	void tokenizer(String str);
	
}

class Implementer implements Methods {
	
	private String delimiter;
	private String[] tokens = new String[0];   // the pieces, empty until tokenizer() is called
	int step;                                  // index of the next token to hand out

	@Override
	public void setDelimiter(String delimiter) {
		
		this.delimiter = delimiter;
		
	}

	@Override
	public String getDelimiter() {
		return delimiter;
		
	}

	// Returns the next token, or "" when they have all been used.
	@Override
	public String nextToken() {
		
		if(tokens.length == step) {
			return "";
		}
		int currentStep = step;                    // remember it, then move on
		step++;
		return tokens[currentStep];
	}

	// Splits the text at the delimiter and starts again from the first token.
	@Override
	public void tokenizer(String str) {
		
		tokens = str.split(Pattern.quote(delimiter));   // quote(): so "." or "|" split as plain characters
		step = 0;
	}
	
}