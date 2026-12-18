# Lab Practice 13 - Iterators (Midterm Study Guide)

## Resources

- [Java 8 `Iterator` documentation](https://docs.oracle.com/javase/8/docs/api/java/util/Iterator.html)

## Instructions

Study guide for the upcoming midterm.

Create a program that creates several collections (Stack, Queue, ArrayList) and create iterators for each one as practice.

Create your own version of the Iterator class in Java. Implement as much functionality as possible (see the documentation link above).

This is so you can understand and learn about the functionality of the Iterator class.

## Code

| File | What it does |
| --- | --- |
| [`Main22/IteratorPractice.java`](src/Main22/IteratorPractice.java) | Lab Practice 13: iterators on a Stack, a Queue and an ArrayList (including it.remove(), a ListIterator going backwards, and the error you get for changing a list while iterating), then the same things with my own MyIterator on MyList. |
| [`Main22/MyIterator.java`](src/Main22/MyIterator.java) | Lab Practice 13: my own version of java.util.Iterator. It has the same four methods: hasNext(), next(), remove() (optional, so by default it throws UnsupportedOperationException) and forEachRemaining(). MyList provides one. No main() here: run IteratorPractice. |
| [`Main22/MyList.java`](src/Main22/MyList.java) | Lab Practice 13: a small array-backed list (add, get, size) that hands out a MyIterator. The iterator works like Java's: next() throws NoSuchElementException at the end, remove() throws IllegalStateException unless next() was just called, and changing the list some other way while iterating throws ConcurrentModificationException ("fail-fast"). MyList is also Iterable, so a for-each loop works on it. No main() here: run IteratorPractice. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab13 - Iterators"
javac -d out $(find src -name "*.java")
java -cp out Main22.IteratorPractice
```
<!-- vscode-run:end -->
