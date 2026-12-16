# Binary Search and Quick Sort

This [Week 10 assignment](https://github.com/ivkrupnov/CSC20-Binary-Serach-And-Quick-Sort) implements two algorithms in Java.

- [BinarySearch.java](src/Main/BinarySearch.java) halves the search range until it finds the target in a sorted array. It returns the index of the match or `-1` if the target is absent.
- [QuickSort.java](src/Main/QuickSort.java) chooses the middle element as the pivot, partitions the array in place, and recursively sorts the two sides.

<!-- vscode-run:start -->
## Run in VS Code

1. One-time setup: install a JDK (17 or newer) and the **Extension Pack for Java** extension. See the [VS Code guide](../../VSCODE_GUIDE.md).
2. Choose **File > Open Folder...** and open this folder, `Binary Search and Quick Sort`. Open only this folder, not the folder above it.
3. Open one of the start files below and click **Run** above `public static void main` (or press **F5**).

| Start file | Class | What happens |
| --- | --- | --- |
| `src/Main/BinarySearch.java` | `Main.BinarySearch` | Prints to the terminal |
| `src/Main/QuickSort.java` | `Main.QuickSort` | Prints to the terminal |

**Terminal** (in VS Code: **Terminal > New Terminal**, which opens in this folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out Main.BinarySearch
java -cp out Main.QuickSort
```

The compiled `.class` files go into `out/`, which git ignores.
<!-- vscode-run:end -->
