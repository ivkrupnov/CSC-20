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

**File > Open Folder... > CSC-20** (the whole repo). [`.vscode/settings.json`](../.vscode/settings.json) puts every project's `src` folder into one Java project, and every class name is unique (`Main`, `Main1`, `Main2`, ...), so any program runs without opening its own folder. Wait for "Java: Ready" in the status bar the first time. If the bottom-left corner says **Restricted Mode**, click it and choose **Trust**: Java does not run until the folder is trusted.

The Explorer shows five folders: **1 - Labs**, **2 - Assignments**, **3 - Class Examples** (by topic), **4 - Midterm Exam** and **5 - Slides and PDFs**. Build output (`out/`) and Eclipse files are hidden. To jump straight to a project, press **Cmd+P** and type part of its name (`lab07`, `hanoi`, `heapify`). The [README](README.md) lists every project with its start file.

## Run a program

- **Run button:** open the file and click **Run** above `main`. Keyboard input goes in the **TERMINAL** panel; Swing programs open a window (on macOS it may open behind VS Code).
- **Terminal:** the comment at the top of every source file ends with a **Run** block, and every project README has a **Run** section. Both give the commands from the CSC-20 folder, for example:

  ```sh
  cd "Mamoun-Phillips/4 - Midterm Exam/Q4 - Tower of Hanoi - TOH"
  javac -d out src/*.java
  java -cp out TOHPS
  ```

- **Arguments:** the 2D Array and Matrix Processing assignment has **2D Array Main10 --menu**, **--gui** and **MatrixProcessingTest** in **Run and Debug** (Ctrl/Cmd+Shift+D); see [`.vscode/launch.json`](../.vscode/launch.json).

## Trace with the debugger

Click left of a line number to set a breakpoint, then click **Debug** above `main`. **F10** steps over a line, **F11** steps into a call (use it to follow recursion), **F5** continues. The **VARIABLES** panel shows every local, and **CALL STACK** shows each recursive call that has not returned yet.

## Renamed classes

Projects reused names like `Main`, so each later copy got a number. The first copy keeps the original name. Duplicate projects were removed later, so some numbers are unused (`Main2`, `Main3`, `Main11`).

| Project | Renamed |
| --- | --- |
| [Tree Traversal Example](3%20-%20Class%20Examples/Trees%20and%20Heaps/Tree%20Traversal%20Example/) | `TreeTraversalExample` → `TreeTraversalExample1` |
| [Q6 - PolymorphicExample1](4%20-%20Midterm%20Exam/Q6%20-%20PolymorphicExample1/) | `Main` → `Main1` |
| [Trace code Example - Recursion Output](3%20-%20Class%20Examples/Recursion/Trace%20code%20Example%20-%20Recursion%20Output/) | `Main` → `Main4` |
| [HeapifyGUI](3%20-%20Class%20Examples/Trees%20and%20Heaps/HeapifyGUI/) | `Main` → `Main5` |
| [Iteration Example 1 - Tree Traversal in an Array](3%20-%20Class%20Examples/Trees%20and%20Heaps/Iteration%20Example%201%20-%20Tree%20Traversal%20in%20an%20Array/) | `Main` → `Main6` |
| [Iteration Example 2 - Tree Traversal GUI](3%20-%20Class%20Examples/Trees%20and%20Heaps/Iteration%20Example%202%20-%20Tree%20Traversal%20GUI/) | `Main` → `Main7`, `BinaryTree` → `BinaryTree1`, `TreeData` → `TreeData1` |
| [Iteration Example 2 - Tree Traversal GUI-2](3%20-%20Class%20Examples/Trees%20and%20Heaps/Iteration%20Example%202%20-%20Tree%20Traversal%20GUI-2/) | `Main` → `Main8`, `BinaryTree` → `BinaryTree2`, `TreeData` → `TreeData2`, `BinaryTreeGUI` → `BinaryTreeGUI1` |
| [MatrixProcessingExample1](3%20-%20Class%20Examples/Arrays%20and%20Searching/MatrixProcessingExample1/) | `Main` → `Main9` |
| [2D Array and Matrix Processing](2%20-%20Assignments/2D%20Array%20and%20Matrix%20Processing/) | `Main` → `Main10` |
| [Java_OOP_SingleFile_Main](3%20-%20Class%20Examples/OOP%20and%20Web/Java_OOP_SingleFile_Main/) | `Main` → `Main12` |
| [Java_OOP_Student_Teacher_CourseSection](3%20-%20Class%20Examples/OOP%20and%20Web/Java_OOP_Student_Teacher_CourseSection/) | `Main` → `Main13`, `CourseSection` → `CourseSection1`, `Student` → `Student1`, `Teacher` → `Teacher1` |

`Iteration Example 2 - Tree Traversal GUI-2` also had one broken line (`TreeData.getTree()` on a class with no getter); it now reads the public field `TreeData2.tree`, so it compiles and runs.

## Troubleshooting

| Problem | Fix |
| --- | --- |
| **Restricted Mode** in the bottom-left corner | Click it and choose **Trust**. |
| No **Run** link above `main` | Wait for "Java: Ready". If it still does not appear, run **Java: Clean Java Language Server Workspace** from the Command Palette (Ctrl/Cmd+Shift+P). |
| The program seems frozen | It is waiting for input: click in the **TERMINAL** panel and type. |
| `javac: command not found` | Install a JDK and restart VS Code. |
| `externally-managed-environment` from pip | Activate the venv first: `source .venv/bin/activate`. |
| `Address already in use` | Another server is still running. Stop it with Ctrl+C in its terminal. |
| Tkinter missing (`additionGUI.py`) | `brew install python-tk` |

## Start files

The [README](README.md) lists every lab, assignment, example and midterm question with a link to its start file. Projects without Java (Pizza HTML page, notebooks, Flask, Spring Boot, TypeScript) have their commands in their own README **Run** section.
