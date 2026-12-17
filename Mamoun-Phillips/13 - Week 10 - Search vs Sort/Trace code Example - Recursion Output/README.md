# Trace code Example - Recursion Output

What does [Main4.java](src/Main4.java) print? Trace `recurse(5)` and `recurse(3)` with `?0>` between them. Each call prints the odd number or `++` for an even number, then calls itself with one less. At `x <= 1`, it prints `***` and returns.

## Output

```text
5++3++***?0>3++***
```

<!-- vscode-run:start -->
## Run

Open the **CSC-20** folder in VS Code, open `src/Main4.java`, and click **Run** above `main`. Or in the terminal, from the CSC-20 folder:

```sh
cd "Mamoun-Phillips/13 - Week 10 - Search vs Sort/Trace code Example - Recursion Output"
javac -d out src/*.java
java -cp out Main4
```
<!-- vscode-run:end -->
