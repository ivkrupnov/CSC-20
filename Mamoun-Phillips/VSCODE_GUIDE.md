# Running the projects in VS Code

## One-time setup

1. Install a JDK 17 or newer (`brew install openjdk`) and VS Code with the **Extension Pack for Java**. For Python and notebooks, also install the **Python** and **Jupyter** extensions.
2. Python packages: in the terminal, from the CSC-20 folder:

   ```sh
   python3 -m venv .venv
   source .venv/bin/activate
   pip install -r requirements.txt
   ```

   Pick **.venv** as the interpreter / notebook kernel when VS Code asks. The speech notebooks also need `brew install portaudio` and `pip install PyAudio`.

## Open everything at once

**File > Open Folder... > CSC-20** (the whole repo). [`.vscode/settings.json`](../.vscode/settings.json) puts every project's `src` folder into one Java project, and every class name is unique (`Main`, `Main1`, `Main2`, ...), so any program runs without opening its own folder. Wait for "Java: Ready" in the status bar the first time.

## Run a program

- **Run button:** open the file and click **Run** above `main`. Keyboard input goes in the **TERMINAL** panel; Swing programs open a window (on macOS it may open behind VS Code).
- **Terminal:** every source file starts with a `TERMINAL` block, and every project README has a **Run** section. Both give the commands from the CSC-20 folder, for example:

  ```sh
  cd "Mamoun-Phillips/12 - Projects and Exam Datapoints/TOH"
  javac -d out src/*.java
  java -cp out TOHPS1
  ```

- **Arguments:** Week 16 has **Week 16 Main10 --menu**, **--gui** and **MatrixProcessingTest** in **Run and Debug** (Ctrl/Cmd+Shift+D); see [`.vscode/launch.json`](../.vscode/launch.json).

## Trace with the debugger

Click left of a line number to set a breakpoint, then click **Debug** above `main`. **F10** steps over a line, **F11** steps into a call (use it to follow recursion), **F5** continues. The **VARIABLES** panel shows every local, and **CALL STACK** shows each recursive call that has not returned yet.

## Renamed classes

Projects reused names like `Main`, so each later copy got a number. The first copy, in folder order, keeps the original name.

| Project | Renamed |
| --- | --- |
| [Tree Traversal Example](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Tree%20Traversal%20Example/) | `TreeTraversalExample` → `TreeTraversalExample1` |
| [Q6-PolymorphicExample1](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q6-PolymorphicExample1/) | `Main` → `Main1` |
| [Find with Swing](12%20-%20Projects%20and%20Exam%20Datapoints/Find%20with%20Swing/) | `SearchArrayGUI` → `SearchArrayGUI1` |
| [LinkListExample 1](12%20-%20Projects%20and%20Exam%20Datapoints/LinkListExample%201/) | `LinkedListCharSearch` → `LinkedListCharSearch1` |
| [OComplexityExamplesGUI](12%20-%20Projects%20and%20Exam%20Datapoints/OComplexityExamplesGUI/) | `ComplexityExamplesGUI` → `ComplexityExamplesGUI1` |
| [PolymorphicExample1](12%20-%20Projects%20and%20Exam%20Datapoints/PolymorphicExample1/) | `Main` → `Main2`, `Animal` → `Animal1`, `Cat` → `Cat1`, `Dog` → `Dog1` |
| [SimpleNestedLoopExample](12%20-%20Projects%20and%20Exam%20Datapoints/SimpleNestedLoopExample/) | `Main` → `Main3` |
| [TOH](12%20-%20Projects%20and%20Exam%20Datapoints/TOH/) | `TOHPS` → `TOHPS1` |
| [Test Stack 2 GUI](12%20-%20Projects%20and%20Exam%20Datapoints/Test%20Stack%202%20GUI/) | `StackGUI` → `StackGUI1`, `StackLauncher` → `StackLauncher1` |
| [Trace code Example](13%20-%20Week%2010%20-%20Search%20vs%20Sort/Trace%20code%20Example/) | `Main` → `Main4` |
| [HeapifyGUI](17%20-%20Programming%20Examples/HeapifyGUI/) | `Main` → `Main5` |
| [Iteration Example 1](17%20-%20Programming%20Examples/Iteration%20Example%201/) | `Main` → `Main6` |
| [Iteration Example 2- GUI](17%20-%20Programming%20Examples/Iteration%20Example%202-%20GUI/) | `Main` → `Main7`, `BinaryTree` → `BinaryTree1`, `TreeData` → `TreeData1` |
| [Iteration Example 2- GUI-2](17%20-%20Programming%20Examples/Iteration%20Example%202-%20GUI-2/) | `Main` → `Main8`, `BinaryTree` → `BinaryTree2`, `TreeData` → `TreeData2`, `BinaryTreeGUI` → `BinaryTreeGUI1` |
| [MatrixProcessingExample1](17%20-%20Programming%20Examples/MatrixProcessingExample1/) | `Main` → `Main9` |
| [Develop a Java application for Two-Dimensional Array Operations and Matrix Processing](18%20-%20Week%2016%20-%20Final%20Week/Develop%20a%20Java%20application%20for%20Two-Dimensional%20Array%20Operations%20and%20Matrix%20Processing/) | `Main` → `Main10` |
| [LinkedListSearchNodes](18%20-%20Week%2016%20-%20Final%20Week/LinkedListSearchNodes/) | `CustomLinkedListSearch` → `CustomLinkedListSearch1` |
| [MatrixProcessingExample1](18%20-%20Week%2016%20-%20Final%20Week/MatrixProcessingExample1/) | `Main` → `Main11`, `CellMultiplication` → `CellMultiplication1`, `Convolution` → `Convolution1`, `MatrixAddition` → `MatrixAddition1`, `MatrixMultiplication` → `MatrixMultiplication1`, `MatrixSubtraction` → `MatrixSubtraction1` |
| [Java_OOP_SingleFile_Main](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/Java_OOP_SingleFile_Main/) | `Main` → `Main12` |
| [Java_OOP_Student_Teacher_CourseSection](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/Java_OOP_Student_Teacher_CourseSection/) | `Main` → `Main13`, `CourseSection` → `CourseSection1`, `Student` → `Student1`, `Teacher` → `Teacher1` |

`Iteration Example 2- GUI-2` also had one broken line (`TreeData.getTree()` on a class with no getter); it now reads the public field `TreeData2.tree`, so it compiles and runs.

## Troubleshooting

| Problem | Fix |
| --- | --- |
| No **Run** link above `main` | Wait for "Java: Ready". If it still does not appear, run **Java: Clean Java Language Server Workspace** from the Command Palette (Ctrl/Cmd+Shift+P). |
| The program seems frozen | It is waiting for input: click in the **TERMINAL** panel and type. |
| `javac: command not found` | Install a JDK and restart VS Code. |
| `externally-managed-environment` from pip | Activate the venv first: `source .venv/bin/activate`. |
| `Address already in use` | Another server is still running. Stop it with Ctrl+C in its terminal. |
| Tkinter missing (`additionGUI.py`) | `brew install python-tk` |

## Start file of every Java project

| Week | Project | Start file |
| --- | --- | --- |
| 02 | [Lab01 - Integer Array Operations](02%20-%20Week%202%20-%20Review%20of%20Java%20Classes/Lab01%20-%20Integer%20Array%20Operations/) | `src/Main/Lab01.java` |
| 04 | [Lab02 - Movie Record Parsing](04%20-%20Week%204%20-%20Review%20of%20Parsing%20and%20Interpreting/Lab02%20-%20Movie%20Record%20Parsing/) | `src/Main2/Lab02.java` |
| 05 | [Lab03 - Bank Account Interfaces](05%20-%20Week%205%20-%20Abstraction/Lab03%20-%20Bank%20Account%20Interfaces/) | `src/Main/Lab03.java` |
| 06 | [ArrayBasicOps - Matrix Calculator](06%20-%20Week%206%20-%20Creating%20Packages%20and%20Importing%20Classes/ArrayBasicOps%20-%20Matrix%20Calculator/) | `src/arrayops/MatrixGUI.java` |
| 06 | [Lab04 - Arithmetic with Java Packages](06%20-%20Week%206%20-%20Creating%20Packages%20and%20Importing%20Classes/Lab04%20-%20Arithmetic%20with%20Java%20Packages/) | `src/Main/Lab04.java` |
| 06 | [TreeTraversalExample - Binary Search Tree and Java this](06%20-%20Week%206%20-%20Creating%20Packages%20and%20Importing%20Classes/TreeTraversalExample%20-%20Binary%20Search%20Tree%20and%20Java%20this/) | `src/ThisJavaExample.java`, `src/TreeTraversalExample.java` |
| 07 | [Lab05 - Array-Based Integer Stack](07%20-%20Week%207%20-%20Stacks%20and%20Practical%20Finite%20State%20Machines/Lab05%20-%20Array-Based%20Integer%20Stack/) | `src/Main/Lab05.java` |
| 08 | [Array Search Examples](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Array%20Search%20Examples/) | `src/SearchOneDimArrayExample1.java`, `src/SearchThreeDimArray.java`, `src/SearchTwoDimArray.java` |
| 08 | [Fibonacci Comparison](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Fibonacci%20Comparison/) | `src/FibonacciComparison.java` |
| 08 | [LinearSearch3D - 3D Array Linear Search](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/LinearSearch3D%20-%203D%20Array%20Linear%20Search/) | `src/LinearSearch3D/LinearSearch.java` |
| 08 | [Tree Traversal Example](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Tree%20Traversal%20Example/) | `src/TreeTraversalExample1.java` |
| 08 | [Tree Traversal important for Exam](08%20-%20Week%208%20-%20Introduction%20to%20Recursion%2C%20Nodes%20%2C%20List%20and%20Trees/Tree%20Traversal%20important%20for%20Exam/) | `src/Main/TreeTraversalExample.java`, `src/Main/TreeTraversalGUI.java` |
| 10 | [Q1- TreeTraversalVisualiverGUI with Quiz](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q1-%20TreeTraversalVisualiverGUI%20with%20Quiz/) | `src/TreeTraversalVisualizer.java` |
| 10 | [Q2- OComplexityExamplesGUI](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q2-%20OComplexityExamplesGUI/) | `src/ComplexityExamplesGUI.java` |
| 10 | [Q3- SimpleNestedLoopExample](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q3-%20SimpleNestedLoopExample/) | `src/Main.java` |
| 10 | [Q4-TOH](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q4-TOH/) | `src/TOHPS.java` |
| 10 | [Q5-Test Stack 2 GUI](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q5-Test%20Stack%202%20GUI/) | `src/StackLauncher.java` |
| 10 | [Q6-PolymorphicExample1](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q6-PolymorphicExample1/) | `src/Main1.java` |
| 10 | [Q7- LinkListExample 1](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q7-%20LinkListExample%201/) | `src/LinkedListCharSearch.java` |
| 10 | [Q8-Find with Swing](10%20-%20Midterm%20Exam%20Nov%202nd%202026/Q8-Find%20with%20Swing/) | `src/SearchArrayGUI.java` |
| 12 | [Find with Swing](12%20-%20Projects%20and%20Exam%20Datapoints/Find%20with%20Swing/) | `src/SearchArrayGUI1.java` |
| 12 | [LinkListExample 1](12%20-%20Projects%20and%20Exam%20Datapoints/LinkListExample%201/) | `src/LinkedListCharSearch1.java` |
| 12 | [LinkedListSearchNodes](12%20-%20Projects%20and%20Exam%20Datapoints/LinkedListSearchNodes/) | `src/CustomLinkedListSearch.java` |
| 12 | [OComplexityExamples](12%20-%20Projects%20and%20Exam%20Datapoints/OComplexityExamples/) | `src/ComplexityExamples.java` |
| 12 | [OComplexityExamplesGUI](12%20-%20Projects%20and%20Exam%20Datapoints/OComplexityExamplesGUI/) | `src/ComplexityExamplesGUI1.java` |
| 12 | [PolymorphicExample1](12%20-%20Projects%20and%20Exam%20Datapoints/PolymorphicExample1/) | `src/Main2.java` |
| 12 | [SimpleNestedLoopExample](12%20-%20Projects%20and%20Exam%20Datapoints/SimpleNestedLoopExample/) | `src/Main3.java` |
| 12 | [TOH](12%20-%20Projects%20and%20Exam%20Datapoints/TOH/) | `src/TOHPS1.java` |
| 12 | [Test Stack 1](12%20-%20Projects%20and%20Exam%20Datapoints/Test%20Stack%201/) | `src/StackTutorial.java` |
| 12 | [Test Stack 2 GUI](12%20-%20Projects%20and%20Exam%20Datapoints/Test%20Stack%202%20GUI/) | `src/StackLauncher1.java` |
| 13 | [Binary Search and Quick Sort](13%20-%20Week%2010%20-%20Search%20vs%20Sort/Binary%20Search%20and%20Quick%20Sort/) | `src/Main/BinarySearch.java`, `src/Main/QuickSort.java` |
| 13 | [BinarySearch](13%20-%20Week%2010%20-%20Search%20vs%20Sort/BinarySearch/) | `src/BinarySearchExample.java` |
| 13 | [Lab07 - Linear Search, Selection Sort, and Binary Search](13%20-%20Week%2010%20-%20Search%20vs%20Sort/Lab07%20-%20Linear%20Search%2C%20Selection%20Sort%2C%20and%20Binary%20Search/) | `src/Main/Lab07.java` |
| 13 | [QuickSortExample](13%20-%20Week%2010%20-%20Search%20vs%20Sort/QuickSortExample/) | `src/QuickSortExample.java` |
| 13 | [Trace code Example](13%20-%20Week%2010%20-%20Search%20vs%20Sort/Trace%20code%20Example/) | `src/Main4.java` |
| 14 | [Lab08 - ArrayList-Backed String Stack](14%20-%20Week%2011%20-%20Arrays%20of%20Objects%20-%20Checkpoint/Lab08%20-%20ArrayList-Backed%20String%20Stack/) | `src/Main/Lab08.java` |
| 15 | [Lab09 - Recursive Array Sum and Maximum](15%20-%20Week%2012%20-%20CSH%20-%20Recursion%20-%20Program%20Stack/Lab09%20-%20Recursive%20Array%20Sum%20and%20Maximum/) | `src/Main/Lab09.java` |
| 16 | [Lab10 - ArrayList and Stack Iterators](16%20-%20Week%2014%20-%20Iterators%20with%20Collections/Lab10%20-%20ArrayList%20and%20Stack%20Iterators/) | `src/Main/Lab10.java` |
| 17 | [BinaryOptimizationDemo](17%20-%20Programming%20Examples/BinaryOptimizationDemo/) | `src/BinaryOptimizationDemo.java` |
| 17 | [CompareTwoTrees](17%20-%20Programming%20Examples/CompareTwoTrees/) | `src/CompareBinaryTrees.java` |
| 17 | [FSM Context](17%20-%20Programming%20Examples/FSM%20Context/) | `src/ContextBasedGUI.java` |
| 17 | [HeapifyGUI](17%20-%20Programming%20Examples/HeapifyGUI/) | `src/Main5.java` |
| 17 | [Iteration Example 1](17%20-%20Programming%20Examples/Iteration%20Example%201/) | `src/Main6.java` |
| 17 | [Iteration Example 2- GUI](17%20-%20Programming%20Examples/Iteration%20Example%202-%20GUI/) | `src/Main7.java` |
| 17 | [Iteration Example 2- GUI-2](17%20-%20Programming%20Examples/Iteration%20Example%202-%20GUI-2/) | `src/Main8.java` |
| 17 | [MatrixProcessingExample1](17%20-%20Programming%20Examples/MatrixProcessingExample1/) | `src/Main9.java` |
| 18 | [Develop a Java application for Two-Dimensional Array Operations and Matrix Processing](18%20-%20Week%2016%20-%20Final%20Week/Develop%20a%20Java%20application%20for%20Two-Dimensional%20Array%20Operations%20and%20Matrix%20Processing/) | `src/Main10.java`, `src/MatrixGUI.java` |
| 18 | [LinkedListSearchNodes](18%20-%20Week%2016%20-%20Final%20Week/LinkedListSearchNodes/) | `src/CustomLinkedListSearch1.java` |
| 18 | [MatrixProcessingExample1](18%20-%20Week%2016%20-%20Final%20Week/MatrixProcessingExample1/) | `src/Main11.java` |
| 19 | [CSC-20 Addition of Two Numbers Java](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/CSC-20-Calculator-Projects/CSC-20%20Addition%20of%20Two%20Numbers%20Java/) | `addition.java`, `additionGUI.java` |
| 19 | [Java_OOP_SingleFile_Main](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/Java_OOP_SingleFile_Main/) | `Main12.java` |
| 19 | [Java_OOP_Student_Teacher_CourseSection](19%20-%20Object%20Oriented%20Projects%20-%20Speech%20to%20Text%2C%20TTS%2C%20LLM%20API%20and%20Object%2C%20Cloud%20Object%20Googel%20API/Java_OOP_Student_Teacher_CourseSection/) | `Main13.java` |
| 20 | [Java_Client](20%20-%20Projects%20-%20OOP%20Web%20Application%20Concepts/CSC20_Web_Services/Java_Client/) | `JavaWebServiceClient.java` |
| 20 | [Java_Local_Function](20%20-%20Projects%20-%20OOP%20Web%20Application%20Concepts/Java_Local_Function/) | `LocalFunctionExample.java` |

Other projects (Pizza HTML page, notebooks, Flask, Spring Boot, TypeScript) have their commands in their own README **Run** section.
