# Lab Practice 8 - Recursion and Big-O

## Resources

- [Building Java Programs lab: Chapter 12, Recursion](https://www.buildingjavaprograms.com/labs/6ed/ch12-recursion.html)
- CodeStepByStep (codestepbystep.com) → Java → recursion (the problems in the screenshots IMG_4317, IMG_4318, IMG_4320 and IMG_4321; not added here yet)
- CodeStepByStep (codestepbystep.com) → Java → bigoh: do as many as you can
- Additional: [CMU 15-110 practice: runtime and Big-O](https://www.cs.cmu.edu/~15110/practice/unit2/runtime-bigO.html)

## Instructions

Practice problems only (no project for this lab).

## Code

| File | What it does |
| --- | --- |
| [`Main18/BigOExamples.java`](src/Main18/BigOExamples.java) | Lab Practice 8: one small method for each common Big-O class, each counting the basic steps it takes. main() prints the step counts for n = 10, 100 and 1000, so you can see how fast each one grows: O(1) stays the same, O(log n) barely grows, O(n) grows 10x, O(n^2) grows 100x. |
| [`Main18/RecursionPractice.java`](src/Main18/RecursionPractice.java) | Lab Practice 8: Building Java Programs chapter 12 / CodeStepByStep recursion problems, each solved with recursion (no loops): starString, writeNums, writeSequence, doubleDigits, writeBinary, sumTo, repeat, isReverse, countToBy and multiplyEvens. main() prints each one's result. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab08 - Recursion and Big-O"
javac -d out $(find src -name "*.java")
java -cp out Main18.BigOExamples
java -cp out Main18.RecursionPractice
```
<!-- vscode-run:end -->
