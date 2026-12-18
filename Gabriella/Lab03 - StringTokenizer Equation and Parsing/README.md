# Lab Assignment 3 - StringTokenizer

## Resources

- Java's `StringTokenizer` (`java.util.StringTokenizer`)

## Part 1: Equation

Create a program that accepts a simple math equation such as `4 + 2 - 5 - 5`. Use two String Tokenizers to retrieve the numbers and operations. You may choose to store these in an array. After gathering both, execute the equation and print out the answer.

Ex. `5 + 6 + 7 - 8` may create two arrays with the contents `[5, 6, 7, 8]` and `["+", "+", "-"]`, and would return `10`.

## Part 2: Parsing

Create a system that accepts the following information values in order such that:

```
Name: Bob Age: 45 Hair Color: Brown
```

You may add additional value information. Parse this string and store the information given.

## Note

Multiple delimiter characters can be specified in a single delimiter string. Any character present in the delimiter string acts as a separator.

```java
StringTokenizer st = new StringTokenizer("2+3-1*8/4", "+-*/");
```

## Code

| File | What it does |
| --- | --- |
| [`main/Lab3.java`](src/main/Lab3.java) | Lab Assignment 3, part 1: reads an equation like 5 + 6 + 7 - 8 and prints its answer (10). Two StringTokenizers split it: one keeps the numbers (operators are the delimiters), the other keeps the operators (digits and spaces are the delimiters). * and / are done before + and -. |
| [`main/PersonInfo.java`](src/main/PersonInfo.java) | Lab Assignment 3, part 2: parses text like "Name: Bob Age: 45 Hair Color: Brown Eye Color: Blue" with a StringTokenizer and stores the values in a PersonInfo object, then prints them. Press Enter at the prompt to use that example. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab03 - StringTokenizer Equation and Parsing"
javac -d out $(find src -name "*.java")
java -cp out main.Lab3
java -cp out main.PersonInfo
```
<!-- vscode-run:end -->
