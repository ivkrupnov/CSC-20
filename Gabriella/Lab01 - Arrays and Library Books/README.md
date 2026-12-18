# Lab Practice 1 - Arrays

## Resources

- [Building Java Programs lab: Chapter 7, Arrays](https://www.buildingjavaprograms.com/labs/5ed/ch07-arrays.html)
- CodeStepByStep (codestepbystep.com) → Java → arrays: `countDuplicates`, `contains`, `arrayMystery` (2, 3, Exam2, Exam4, Exam5, Exam6), `arrayReferenceMystery`

## Additional practice

Create a class that represents a **Library**.

The Library should store a "shelf" of **Book** objects (another class). These books should have variables that represent their title, page count, genre, and summary. You may add any additional variables that come to mind.

Readers at the Library should be able to check out books and put books back onto the "shelf". Include methods that accomplish this functionality in the Library class.

Note: if a book is not available, the Reader should not be able to check out the book until someone checks it back in.

Expected:

- Class `Library`
- Class `Book`

## Code

| File | What it does |
| --- | --- |
| [`Lab1/Exercise5.java`](src/Lab1/Exercise5.java) | CSE 142 Lab 7 (read numbers, print them forwards and backwards) plus the Building Java Programs chapter 7 array exercises: minGap, percentEven, copyRange, equals, append, swapAll and longestSortedSequence. Type how many numbers, then the numbers. |
| [`Main/Book.java`](src/Main/Book.java) | One library book: title, page count, genre, summary, and whether it is available. Used by Library; no main() here: run Library. |
| [`Main/LabPractice.java`](src/Main/LabPractice.java) | Building Java Programs (CSE 142) Lab 7: read some numbers into an array, then print them forwards and backwards. |
| [`Main/Library.java`](src/Main/Library.java) | Lab Practice 1 additional practice: a shelf (ArrayList) of Book objects. CheckOut() lends a book only if it is available; CheckIn() puts it back. main() runs the test cases. |
| [`Main2/TriangleCount.java`](src/Main2/TriangleCount.java) | Building Java Programs arrays lab: max, printForward, printBackward, minGap and percentEven on int arrays (started from the triangle-number debugging exercise). |
| [`Main3/exercise13.java`](src/Main3/exercise13.java) | CopyRange(): copies part of one array into another (Building Java Programs chapter 7). |
| [`Main3/exercise14.java`](src/Main3/exercise14.java) | Array exercises: equals, append, swapAll and longestSortedSequence (Building Java Programs chapter 7). |
| [`PromptNumbers.java`](src/PromptNumbers.java) | The CSE 142 Lab 7 starter (from the loose 'practice' file in Eclipse), now finished: reads some numbers into an array, then prints them forwards and backwards. (src/Main/LabPractice.java is your earlier finished copy of the same lab.) |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab01 - Arrays and Library Books"
javac -d out $(find src -name "*.java")
java -cp out Lab1.Exercise5
java -cp out Main.LabPractice
java -cp out Main.Library
java -cp out Main2.TriangleCount
java -cp out Main3.exercise13
java -cp out Main3.exercise14
java -cp out PromptNumbers
```
<!-- vscode-run:end -->
