# Programming Examples

| Example | Start here | What it does |
| --- | --- | --- |
| [CompareTwoTrees](CompareTwoTrees/) | [`CompareBinaryTrees`](CompareTwoTrees/src/CompareBinaryTrees.java) | Compare two binary trees recursively to check that their shapes and node values match. |
| [BinaryOptimizationDemo](BinaryOptimizationDemo/) | [`BinaryOptimizationDemo`](BinaryOptimizationDemo/src/BinaryOptimizationDemo.java) | Compare multiplication by 16 with a left shift and test odd or even numbers with a bit mask. |
| [FSM Context](FSM%20Context/) | [`ContextBasedGUI`](FSM%20Context/src/ContextBasedGUI.java) | Switch between teacher, student, and admin views and try the two-question student quiz. |
| [Iteration Example 1](Iteration%20Example%201/) | [`Main`](Iteration%20Example%201/src/Main.java) | Print preorder, inorder, and postorder traversals of a binary tree stored in an array. |
| [Iteration Example 2- GUI](Iteration%20Example%202-%20GUI/) | [`Main`](Iteration%20Example%202-%20GUI/src/Main.java) | Draw the tree and show the rule and visit order for each traversal. |
| [Iteration Example 2- GUI-2](Iteration%20Example%202-%20GUI-2/) | [`Main`](Iteration%20Example%202-%20GUI-2/src/Main.java) | Compare the version that exposes the tree as a public field. See the build note below. |
| [HeapifyGUI](HeapifyGUI/) | [`Main`](HeapifyGUI/src/Main.java) | Step through the comparisons and swaps that turn an array into a min-heap. |
| [Speech2TextPython OOP Example Mamoun](Speech2TextPython%20OOP%20Example%20Mamoun/) | Python notebooks | List microphones, record a five-second audio clip, and transcribe speech. |
| [Web Service add two numbers with Text](Web%20Service%20add%20two%20numbers%20with%20Text/) | [Flask notebook](Web%20Service%20add%20two%20numbers%20with%20Text/Adding2NumbersWith%20Message.ipynb) | Send two numbers and a message to a Flask endpoint and get their sum and a timestamped reply. |

Compile each Java example separately. Several projects use the class name `Main`.

**Iteration Example 2** — [GUI](Iteration%20Example%202-%20GUI/) runs as supplied. In [GUI-2](Iteration%20Example%202-%20GUI-2/), [TreeData.java](Iteration%20Example%202-%20GUI-2/src/TreeData.java) exposes a field, but [BinaryTreeGUI.java](Iteration%20Example%202-%20GUI-2/src/BinaryTreeGUI.java#L42) calls a missing getter. To run this version, replace `TreeData.getTree()` with `TreeData.tree` on line 42.

## Develop a Java application for Two-Dimensional Array Operations and Matrix Processing

- [Assignment.pdf](Assignment.pdf) describes the five operations and shows how to calculate each result.
- [MatrixProcessingExample1](MatrixProcessingExample1/) includes the Java source and instructions for running the example.
- [Week 16 solution](../18%20-%20Week%2016%20-%20Final%20Week/Develop%20a%20Java%20application%20for%20Two-Dimensional%20Array%20Operations%20and%20Matrix%20Processing/) runs the assignment examples and accepts custom matrices.
