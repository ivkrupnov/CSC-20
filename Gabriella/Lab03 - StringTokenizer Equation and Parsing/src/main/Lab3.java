/*
 * Lab3 - Lab Assignment 3, part 1: reads an equation like 5 + 6 + 7 - 8 and prints its answer (10).
 * Two StringTokenizers split it: one keeps the numbers (operators are the delimiters), the other keeps
 * the operators (digits and spaces are the delimiters). * and / are done before + and -.
 *
 * Run (from the CSC-20 folder):
 *   cd "Gabriella/Lab03 - StringTokenizer Equation and Parsing"
 *   javac -d out $(find src -name "*.java")
 *   java -cp out main.Lab3
 */
package main;
import java.util.StringTokenizer;

import java.util.Scanner;
import java.util.ArrayList;


public class Lab3 {
	public static void main(String[] args) {

		Scanner scanner = new Scanner(System.in);
		System.out.println("Write a equation to solve: ");
		String expression = scanner.nextLine();                 // e.g. "5 + 6 + 7 - 8"
		scanner.close();

		ArrayList<String> numbersList = new ArrayList<>();
		ArrayList<String> operatorsList = new ArrayList<>();

		String operators = "+-*/";

		// Tokenizer 1: every operator is a delimiter, so only the numbers come out.
		StringTokenizer numberTokens = new StringTokenizer(expression, operators);
		while (numberTokens.hasMoreTokens()) {
			String token = numberTokens.nextToken().trim();     // " 6 " -> "6"
			if (!token.isEmpty()) {
				numbersList.add(token);
			}
		}

		// Tokenizer 2: digits, dots and spaces are delimiters, so only the operators come out.
		StringTokenizer operatorTokens = new StringTokenizer(expression, "0123456789. ");
		while (operatorTokens.hasMoreTokens()) {
			operatorsList.add(operatorTokens.nextToken());
		}

		String[] numbersArray = numbersList.toArray(new String[0]);       // [5, 6, 7, 8]
		String[] operatorsArray = operatorsList.toArray(new String[0]);   // [+, +, -]

		if (numbersArray.length == 0 || operatorsArray.length != numbersArray.length - 1) {
			System.out.println("Please type numbers with one operator between each pair, e.g. 4 + 2 - 5.");
			return;
		}

		double[] realNumbersArray = new double[numbersArray.length];
		for(int i = 0; i < realNumbersArray.length; i++) {
			realNumbersArray[i] = Double.parseDouble(numbersArray[i]);   // "5" -> 5.0
		}

		System.out.println("Numbers: " + numbersList + "  Operators: " + operatorsList);
		double answer = solve(realNumbersArray, operatorsArray);
		if (answer == (long) answer) {
			System.out.println("Answer: " + (long) answer);             // 10 instead of 10.0
		} else {
			System.out.println("Answer: " + answer);
		}
	}

	// Evaluates numbers[0] op[0] numbers[1] op[1] ... with * and / first, then + and - left to right.
	public static double solve(double[] numbers, String[] ops) {
		// Pass 1: fold every * and / into the number before it.
		ArrayList<Double> terms = new ArrayList<>();
		ArrayList<String> addOps = new ArrayList<>();
		terms.add(numbers[0]);
		for (int i = 0; i < ops.length; i++) {
			double next = numbers[i + 1];
			int last = terms.size() - 1;
			if (ops[i].equals("*")) {
				terms.set(last, terms.get(last) * next);
			} else if (ops[i].equals("/")) {
				terms.set(last, terms.get(last) / next);
			} else {
				terms.add(next);                                 // + or -: handled in pass 2
				addOps.add(ops[i]);
			}
		}

		// Pass 2: + and - from left to right.
		double sum = terms.get(0);
		for (int i = 0; i < addOps.size(); i++) {
			if (addOps.get(i).equals("+")) {
				sum = sum + terms.get(i + 1);
			} else {
				sum = sum - terms.get(i + 1);
			}
		}
		return sum;
	}
}
