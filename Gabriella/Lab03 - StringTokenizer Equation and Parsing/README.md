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

Not added yet.
