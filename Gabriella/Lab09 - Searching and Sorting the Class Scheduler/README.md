# Lab Practice 9 - Searching and Sorting

## Resources

- [Building Java Programs lab: Chapter 13, Searching and Sorting](https://www.buildingjavaprograms.com/labs/6ed/ch13-searching-sorting.html)
- Builds on the Class Scheduler from [Lab Practice 2](../Lab02%20-%20Class%20Scheduler%20and%20Car%20Objects/)

## Instructions

Go back to Lab Practice #2 and implement a binary search algorithm on the classes.

Also, implement a selection sort that sorts the classes based on the class name and class section, professor, and class time. Each of these sorts should be different methods.

If you want to go the extra mile, look up insertion and merge sort and implement one of the above methods as one of those types of sorts instead.

## Code

| File | What it does |
| --- | --- |
| [`Main19/ClassScheduler.java`](src/Main19/ClassScheduler.java) | Lab Practice 9: the Lab 2 scheduler with searching and sorting. Three selection sorts (by class name and section, by professor, by time), a merge sort by class name and section (the "extra mile"), and a binary search by class name and section. No main() here: run Lab09. |
| [`Main19/Course.java`](src/Main19/Course.java) | One class in the Lab 9 scheduler (the Lab Practice 2 Course plus days and a 24-hour start time so classes can be sorted by time). No main() here: run Lab09. |
| [`Main19/Lab09.java`](src/Main19/Lab09.java) | Lab Practice 9: a Scanner menu for the class scheduler. List the 12 classes, sort them by name and section, professor or time (selection sort) or by name with merge sort, and find a class by name and section with binary search, then enroll in it. |

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open a file that has `main`, and click **Run** above it. Or in the terminal, from the CSC-20 folder:

```sh
cd "Gabriella/Lab09 - Searching and Sorting the Class Scheduler"
javac -d out $(find src -name "*.java")
java -cp out Main19.Lab09
```
<!-- vscode-run:end -->
