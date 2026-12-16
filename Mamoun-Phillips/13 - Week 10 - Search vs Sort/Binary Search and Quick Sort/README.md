# Binary Search and Quick Sort

This [Week 10 assignment](https://github.com/ivkrupnov/CSC20-Binary-Serach-And-Quick-Sort) implements two algorithms in Java.

- [BinarySearch.java](src/Main/BinarySearch.java) halves the search range until it finds the target in a sorted array. It returns the index of the match or `-1` if the target is absent.
- [QuickSort.java](src/Main/QuickSort.java) chooses the middle element as the pivot, partitions the array in place, and recursively sorts the two sides.

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open one of `src/Main/BinarySearch.java`, `src/Main/QuickSort.java`, and click **Run** above `main`. Or in the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/13 - Week 10 - Search vs Sort/Binary Search and Quick Sort"
javac -d out src/Main/*.java
java -cp out Main.BinarySearch
java -cp out Main.QuickSort
```
<!-- vscode-run:end -->
