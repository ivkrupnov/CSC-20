# Lab Practice 6 - Stacks and Queues

## Resources

- [Building Java Programs lab: Chapter 14, Stacks and Queues](https://www.buildingjavaprograms.com/labs/6ed/ch14-stacks-queues.html)

## Instructions

Make a basic adventure game that lasts at least 5 or so nodes and enables users to go back to a previous node they've visited.

For example (you may borrow from this idea but please make your own):

```
You are at a doorway with a blank equation. Find parts of the equation to pass.
A + B = C
Options: solve, turn left, turn right
U: Turn Right
To your right is a math equation. 8^2 = ?
Options: solve, go back
U: solve
U: 64
You got the answer correct. A is equal to 7
Options: go back
(On the return screen, A is now replaced with 7)
...
```

Something like this isn't that complicated to do, especially once you've got a hang of how Stack works.

## Code

| File | What it does |
| --- | --- |
| [`Main15/Exercise2.java`](src/Main15/Exercise2.java) | Building Java Programs chapter 14 (stacks and queues): stutter() doubles every value in a stack, equals() compares two stacks, and isPalindrome() checks a queue. equals() and isPalindrome() give the stack/queue back unchanged when they finish. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab06 - Stack Adventure Game"
javac -d out $(find src -name "*.java")
java -cp out Main15.Exercise2
```
<!-- vscode-run:end -->
