# Running these projects in VS Code

This guide covers every project in this folder. Each project's own `README` has a **Run in VS Code** section with its exact start file and terminal commands, and each Java file has a header comment with the same steps.

## 1. One-time setup

| Install | Needed for | How |
| --- | --- | --- |
| **JDK 17 or newer** | All Java projects | [Adoptium Temurin](https://adoptium.net/) or `brew install openjdk`. Check with `java -version` and `javac -version` in a terminal. |
| **VS Code** | Everything | [code.visualstudio.com](https://code.visualstudio.com/) |
| **Extension Pack for Java** (Microsoft) | Java: Run button, debugger, error checking | Extensions view (Ctrl/Cmd+Shift+X), search "Extension Pack for Java" |
| **Python 3** + **Python** extension | `.py` projects | [python.org](https://www.python.org/) or `brew install python` |
| **Jupyter** extension | `.ipynb` notebooks | Extensions view, search "Jupyter" |
| **Live Server** extension (optional) | `PizzaHTML2ReadsDATA.html` | Extensions view, search "Live Server" |
| **Node.js** (optional) | TypeScript Express server | [nodejs.org](https://nodejs.org/) |
| **Maven** (optional) | Spring Boot server | `brew install maven` |

After installing the JDK, restart VS Code. If you have more than one JDK, open the Command Palette (Ctrl/Cmd+Shift+P) and run **Java: Configure Java Runtime**.

## 2. The golden rule: open ONE project folder

Use **File > Open Folder...** and pick the project folder itself, the one that contains `src/` (for example `12 - Projects and Exam Datapoints/TOH`). Do **not** open the whole `CSC-20` repository or a week folder.

Why: many projects reuse the same class names (`Main`, `TreeTraversalExample`, `BinaryTree`, ...). If VS Code sees two of them in one workspace it reports errors like *"The type Main is already defined"*, and the Run button may start the wrong program.

Each Java project folder already contains `.vscode/settings.json`, which tells VS Code that the source code is in `src/` (`"java.project.sourcePaths": ["src"]`).

## 3. Running a Java program

1. Open the start file (see the table below or the project's README).
2. Wait until the status bar shows the Java extension is ready (a thumbs-up or "Java: Ready").
3. Click **Run** just above `public static void main(String[] args)`, or press **F5**.
4. Where things appear:
   - **Console output** and **keyboard input** use the **TERMINAL** panel. When a program uses `Scanner(System.in)`, click in the terminal, type, and press Enter.
   - **Swing programs** open a separate window. On macOS it can open behind VS Code: look for the Java icon in the Dock.
5. Stop a program with the red square on the debug toolbar, by closing its window, or with Ctrl+C in the terminal.

**Packages:** if a file starts with `package Main;`, it must stay in `src/Main/`. In the terminal you then run it with its full name, `java -cp out Main.Lab01`.

**Command-line arguments:** the Week 16 matrix project has ready-made launch configurations (**Main --menu**, **Main --gui**, **MatrixProcessingTest**) in its `.vscode/launch.json`. Open **Run and Debug** (Ctrl/Cmd+Shift+D), pick one in the drop-down, and press the green arrow.

**Terminal instead of the Run button** (**Terminal > New Terminal** opens in the project folder):

```sh
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out ClassNameWithPackage
```

`out/` holds the compiled `.class` files and is ignored by git.

## 4. Tracing code with the debugger (for "trace this on a small input")

1. Click in the gutter left of a line number to set a **breakpoint** (red dot), or press F9 on that line.
2. Click **Debug** above `main` (instead of **Run**), or press F5.
3. When execution stops on the breakpoint:
   - **F10** steps over one line, and **F11** steps into a method call. Use **F11** to follow recursion one call at a time.
   - The **VARIABLES** panel shows every local variable (`low`, `high`, `mid`, `i`, `top`, ...) and lets you expand arrays and objects.
   - The **CALL STACK** panel shows each recursive call (`inOrder`, `heapify`, `recurseSum`, ...) that has not returned yet.
   - **WATCH** lets you add an expression such as `a[mid]` or `node.left == null`.
4. **F5** continues to the next breakpoint, and **Shift+F5** stops.

**Live modification:** edit the code, save (Cmd/Ctrl+S), and click **Run** again. For example, change the test array or the search target, or add an edge-case check such as an empty array. VS Code recompiles automatically.

## 5. Python scripts, notebooks, and web projects

- **Python file (`.py`):** open the project folder, then in the terminal run `python3 -m venv .venv`, then `source .venv/bin/activate`, then `pip install -r requirements.txt` (when the project has that file). Pick that interpreter with **Python: Select Interpreter** and click the **Run Python File** triangle.
- **Notebook (`.ipynb`):** open it, click **Select Kernel** (top right), choose Python 3, and run cells with Shift+Enter. If VS Code asks to install `ipykernel`, click **Install**. Each notebook's first cell explains its own setup.
- **Flask servers:** run `app.py`. The terminal shows `Running on http://127.0.0.1:PORT`. Leave it running and test from a browser, `curl`, Postman, or the Java client. Stop it with Ctrl+C.
- **Spring Boot:** `mvn spring-boot:run` in `Java_SpringBoot_Server` (or use the Spring Boot Dashboard extension).
- **TypeScript Express:** `npm install`, then `npm start` in `TypeScript_Node_Express_Server`.
- **HTML that loads JSON:** right-click `PizzaHTML2ReadsDATA.html` and choose **Open with Live Server**, or run `python3 -m http.server 8000` in that folder and open `http://localhost:8000/PizzaHTML2ReadsDATA.html`. Browsers block `fetch()` for `file://` pages.

## 6. Troubleshooting

| Problem | Fix |
| --- | --- |
| *"The type X is already defined"* or duplicate-class errors | You opened a parent folder. Open just the project folder (section 2). |
| *"The declared package ... does not match the expected package"* | Open the project folder that contains `src/`, or keep the file in the folder named after its package. |
| No **Run** link above `main` | Wait for the Java extension to finish loading, or run **Java: Clean Java Language Server Workspace** from the Command Palette and reload. |
| `javac: command not found` | Install a JDK (not just a JRE) and restart VS Code and the terminal. |
| The program seems frozen | It is waiting for keyboard input. Click in the **TERMINAL** panel and type. |
| Swing window does not appear | Check the Dock or taskbar. The window may be behind VS Code. |
| `Iteration Example 2- GUI-2` does not compile | Expected. Its `TreeData` has no `getTree()` method. See that project's README. |
| `Address already in use` / port busy | Another server is still running. Stop it with Ctrl+C in its terminal. |
| Notebook says module not found | Install the package into the selected kernel, for example `%pip install pandas` in a cell. |

## 7. Every Java project: folder and start file

Open the folder in the **Project** column, then the **Start file**.

| Week | Project (open this folder) | Start file | Runs as |
| --- | --- | --- | --- |
| 02 | [Lab01 - Integer Array Operations](02%20-%20Week%202%20-%20Review%20of%20Java%20Classes/Lab01%20-%20Integer%20Array%20Operations/) | `src/Main/Lab01.java` | console |
| 04 | [Lab02 - Movie Record Parsing](04%20-%20Week%204%20-%20Review%20of%20Parsing%20and%20Interpreting/Lab02%20-%20Movie%20Record%20Parsing/) | `src/Main2/Lab02.java` | console |
| 05 | [Lab03 - Bank Account Interfaces](05%20-%20Week%205%20-%20Abstraction/Lab03%20-%20Bank%20Account%20Interfaces/) | `src/Main/Lab03.java` | console |
| 06 | [ArrayBasicOps - Matrix Calculator](06%20-%20Week%206%20-%20Creating%20Packages%20and%20Importing%20Classes/ArrayBasicOps%20-%20Matrix%20Calculator/) | `src/arrayops/MatrixGUI.java` | window |
| 06 | [Lab04 - Arithmetic with Java Packages](06%20-%20Week%206%20-%20Creating%20Packages%20and%20Importing%20Classes/Lab04%20-%20Arithmetic%20with%20Java%20Packages/) | `src/Main/Lab04.java` | console |
| 06 | [TreeTraversalExample - Binary Search Tree and Java this](06%20-%20Week%206%20-%20Creating%20Packages%20and%20Importing%20Classes/TreeTraversalExample%20-%20Binary%20Search%20Tree%20and%20Java%20this/) | `src/ThisJavaExample.java`, `src/TreeTraversalExample.java` | console |
| 07 | [Lab05 - Array-Based Integer Stack](07%20-%20Week%207%20-%20Stacks%20and%20Practical%20Finite%20State%20Machines/Lab05%20-%20Array-Based%20Integer%20Stack/) | `src/Main/Lab05.java` | console |
| 08 | [Array Search Examples](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Array%20Search%20Examples/) | `src/SearchOneDimArrayExample1.java`, `src/SearchThreeDimArray.java`, `src/SearchTwoDimArray.java` | keyboard input |
| 08 | [Fibonacci Comparison](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Fibonacci%20Comparison/) | `src/FibonacciComparison.java` | keyboard input |
| 08 | [LinearSearch3D - 3D Array Linear Search](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/LinearSearch3D%20-%203D%20Array%20Linear%20Search/) | `src/LinearSearch3D/LinearSearch.java` | keyboard input |
| 08 | [Tree Traversal Example](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Tree%20Traversal%20Example/) | `src/TreeTraversalExample.java` | console |
| 08 | [Tree Traversal important for Exam](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Tree%20Traversal%20important%20for%20Exam/) | `src/Main/TreeTraversalExample.java`, `src/Main/TreeTraversalGUI.java` | console, window |
| 10 | [Q1- TreeTraversalVisualiverGUI with Quiz](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q1-%20TreeTraversalVisualiverGUI%20with%20Quiz/) | `src/TreeTraversalVisualizer.java` | window |
| 10 | [Q2- OComplexityExamplesGUI](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q2-%20OComplexityExamplesGUI/) | `src/ComplexityExamplesGUI.java` | window |
| 10 | [Q3- SimpleNestedLoopExample](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q3-%20SimpleNestedLoopExample/) | `src/Main.java` | console |
| 10 | [Q4-TOH](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q4-TOH/) | `src/TOHPS.java` | console |
| 10 | [Q5-Test Stack 2 GUI](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q5-Test%20Stack%202%20GUI/) | `src/StackLauncher.java` | window |
| 10 | [Q6-PolymorphicExample1](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q6-PolymorphicExample1/) | `src/Main.java` | console |
| 10 | [Q7- LinkListExample 1](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q7-%20LinkListExample%201/) | `src/LinkedListCharSearch.java` | keyboard input |
| 10 | [Q8-Find with Swing](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q8-Find%20with%20Swing/) | `src/SearchArrayGUI.java` | window |
| 12 | [Find with Swing](12%20-%20Projects%20and%20Exam%20Datapoints/Find%20with%20Swing/) | `src/SearchArrayGUI.java` | window |
| 12 | [LinkListExample 1](12%20-%20Projects%20and%20Exam%20Datapoints/LinkListExample%201/) | `src/LinkedListCharSearch.java` | keyboard input |
| 12 | [LinkedListSearchNodes](12%20-%20Projects%20and%20Exam%20Datapoints/LinkedListSearchNodes/) | `src/CustomLinkedListSearch.java` | keyboard input |
| 12 | [OComplexityExamples](12%20-%20Projects%20and%20Exam%20Datapoints/OComplexityExamples/) | `src/ComplexityExamples.java` | keyboard input |
| 12 | [OComplexityExamplesGUI](12%20-%20Projects%20and%20Exam%20Datapoints/OComplexityExamplesGUI/) | `src/ComplexityExamplesGUI.java` | window |
| 12 | [PolymorphicExample1](12%20-%20Projects%20and%20Exam%20Datapoints/PolymorphicExample1/) | `src/Main.java` | console |
| 12 | [SimpleNestedLoopExample](12%20-%20Projects%20and%20Exam%20Datapoints/SimpleNestedLoopExample/) | `src/Main.java` | console |
| 12 | [TOH](12%20-%20Projects%20and%20Exam%20Datapoints/TOH/) | `src/TOHPS.java` | console |
| 12 | [Test Stack 1](12%20-%20Projects%20and%20Exam%20Datapoints/Test%20Stack%201/) | `src/StackTutorial.java` | keyboard input |
| 12 | [Test Stack 2 GUI](12%20-%20Projects%20and%20Exam%20Datapoints/Test%20Stack%202%20GUI/) | `src/StackLauncher.java` | window |
| 13 | [Binary Search and Quick Sort](13%20-%20Week%2010%20-%20Search%20vs%20Sort/Binary%20Search%20and%20Quick%20Sort/) | `src/Main/BinarySearch.java`, `src/Main/QuickSort.java` | console |
| 13 | [BinarySearch](13%20-%20Week%2010%20-%20Search%20vs%20Sort/BinarySearch/) | `src/BinarySearchExample.java` | console |
| 13 | [Lab07 - Linear Search, Selection Sort, and Binary Search](13%20-%20Week%2010%20-%20Search%20vs%20Sort/Lab07%20-%20Linear%20Search%2C%20Selection%20Sort%2C%20and%20Binary%20Search/) | `src/Main/Lab07.java` | console |
| 13 | [QuickSortExample](13%20-%20Week%2010%20-%20Search%20vs%20Sort/QuickSortExample/) | `src/QuickSortExample.java` | console |
| 13 | [Trace code Example](13%20-%20Week%2010%20-%20Search%20vs%20Sort/Trace%20code%20Example/) | `src/Main.java` | console |
| 14 | [Lab08 - ArrayList-Backed String Stack](14%20-%20Week%2011%20-%20Arrays%20of%20Objects%20-%20Checkpoint/Lab08%20-%20ArrayList-Backed%20String%20Stack/) | `src/Main/Lab08.java` | console |
| 15 | [Lab09 - Recursive Array Sum and Maximum](15%20-%20Week%2012%20-%20CSH%20-%20Recursion%20-%20Program%20Stack/Lab09%20-%20Recursive%20Array%20Sum%20and%20Maximum/) | `src/Main/Lab09.java` | console |
| 16 | [Lab10 - ArrayList and Stack Iterators](16%20-%20Week%2014%20-%20Iterators%20with%20Collections/Lab10%20-%20ArrayList%20and%20Stack%20Iterators/) | `src/Main/Lab10.java` | console |
| 17 | [BinaryOptimizationDemo](17%20-%20Programming%20Examples/BinaryOptimizationDemo/) | `src/BinaryOptimizationDemo.java` | console |
| 17 | [CompareTwoTrees](17%20-%20Programming%20Examples/CompareTwoTrees/) | `src/CompareBinaryTrees.java` | console |
| 17 | [FSM Context](17%20-%20Programming%20Examples/FSM%20Context/) | `src/ContextBasedGUI.java` | window |
| 17 | [HeapifyGUI](17%20-%20Programming%20Examples/HeapifyGUI/) | `src/Main.java` | window |
| 17 | [Iteration Example 1](17%20-%20Programming%20Examples/Iteration%20Example%201/) | `src/Main.java` | console |
| 17 | [Iteration Example 2- GUI](17%20-%20Programming%20Examples/Iteration%20Example%202-%20GUI/) | `src/Main.java` | window |
| 17 | [Iteration Example 2- GUI-2](17%20-%20Programming%20Examples/Iteration%20Example%202-%20GUI-2/) | `src/Main.java` | window |
| 17 | [MatrixProcessingExample1](17%20-%20Programming%20Examples/MatrixProcessingExample1/) | `src/Main.java` | console |
| 18 | [Develop a Java application for Two-Dimensional Array Operations and Matrix Processing](18%20-%20Week%2016%20-%20Final%20Week/Develop%20a%20Java%20application%20for%20Two-Dimensional%20Array%20Operations%20and%20Matrix%20Processing/) | `src/Main.java`, `src/MatrixGUI.java` | console; `--menu` keyboard; `--gui` window |
| 18 | [LinkedListSearchNodes](18%20-%20Week%2016%20-%20Final%20Week/LinkedListSearchNodes/) | `src/CustomLinkedListSearch.java` | keyboard input |
| 18 | [MatrixProcessingExample1](18%20-%20Week%2016%20-%20Final%20Week/MatrixProcessingExample1/) | `src/Main.java` | console |
| 19 | [CSC-20 Addition of Two Numbers Java](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/CSC-20-Calculator-Projects/CSC-20%20Addition%20of%20Two%20Numbers%20Java/) | `addition.java`, `additionGUI.java` | keyboard input, window |
| 19 | [Java_OOP_SingleFile_Main](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/Java_OOP_SingleFile_Main/) | `Main.java` | console |
| 19 | [Java_OOP_Student_Teacher_CourseSection](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/Java_OOP_Student_Teacher_CourseSection/) | `Main.java` | console |
| 20 | [Java_Client](20%20-%20Projects%20-%20OOP%20Web%20Application%20Concepts/CSC20_Web_Services/Java_Client/) | `JavaWebServiceClient.java` | console |
| 20 | [Java_Local_Function](20%20-%20Projects%20-%20OOP%20Web%20Application%20Concepts/Java_Local_Function/) | `LocalFunctionExample.java` | console |

## 8. Other projects

| Project | What to open | How to run |
| --- | --- | --- |
| [PizzaMenu - HTML and JSON Example](07%20-%20Week%207%20-%20Stacks%20and%20Practical%20Finite%20State%20Machines/PizzaMenu%20-%20HTML%20and%20JSON%20Example/) | `pizza_menu.html`, `PizzaHTML2ReadsDATA.html` | Static page: open in a browser. JSON page: Live Server or `python3 -m http.server` |
| [Linear regression (DocMamounP)](09%20-%20Projects%208%20-%20Design%20a%20Linear%20regression%20ML-Object%20in%20Java/DocMamounP/) | `1_linear_regression1.ipynb` | Jupyter. Needs `pandas numpy scikit-learn matplotlib` |
| [ExcelData](09%20-%20Projects%208%20-%20Design%20a%20Linear%20regression%20ML-Object%20in%20Java/ExcelData/) | `ExcelApp1-1.ipynb` | Jupyter. Needs `openpyxl` |
| [Speech to Text notebooks](17%20-%20Programming%20Examples/Speech2TextPython%20OOP%20Example%20Mamoun/) (same as in folder 19) | `Testing recording Mamoun1.ipynb`, then `Mamoun S2T Example-v2.ipynb` | Jupyter. Needs `SpeechRecognition PyAudio`, a microphone, and internet |
| [Flask add-two-numbers notebook](17%20-%20Programming%20Examples/Web%20Service%20add%20two%20numbers%20with%20Text/) (same as in folder 20) | `Adding2NumbersWith Message.ipynb` | Jupyter. Run the Flask cell, then `curl --json @request.json http://127.0.0.1:5000/add` |
| [Calculator (Python)](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/CSC-20-Calculator-Projects/CSC-20%20Addition%20of%20Two%20Numbers%20Python/) | `addition.py`, `additionGUI.py`, `app.py` | Run Python File. `app.py` needs `pip install -r requirements.txt` |
| [Google Sheets Addition Logger](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/csc20-google-sheets-addition-logger/) | `app.py` | Needs `.env` and a Google service-account key. See its README |
| [Python Flask server + Java client](20%20-%20Projects%20-%20OOP%20Web%20Application%20Concepts/CSC20_Web_Services/) | `CSC20.code-workspace` | Terminal > Run Task: Set up Flask, Start Flask, Run Java client |
| [Spring Boot server](20%20-%20Projects%20-%20OOP%20Web%20Application%20Concepts/Java_SpringBoot_Server/) | the folder with `pom.xml` | `mvn spring-boot:run` (port 3000) |
| [TypeScript Express server](20%20-%20Projects%20-%20OOP%20Web%20Application%20Concepts/TypeScript_Node_Express_Server/) | the folder with `package.json` | `npm install`, then `npm start` (port 3000) |
