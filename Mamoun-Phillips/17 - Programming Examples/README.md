# Programming Examples

| Example | Start here | What it does |
| --- | --- | --- |
| [CompareTwoTrees](CompareTwoTrees/) | [`CompareBinaryTrees`](CompareTwoTrees/src/CompareBinaryTrees.java) | Compare two binary trees recursively to check that their shapes and node values match. |
| [BinaryOptimizationDemo - Bit Shift and Mask](BinaryOptimizationDemo%20-%20Bit%20Shift%20and%20Mask/) | [`BinaryOptimizationDemo`](BinaryOptimizationDemo%20-%20Bit%20Shift%20and%20Mask/src/BinaryOptimizationDemo.java) | Compare multiplication by 16 with a left shift and test odd or even numbers with a bit mask. |
| [FSM Context - Teacher Student Admin Views](FSM%20Context%20-%20Teacher%20Student%20Admin%20Views/) | [`ContextBasedGUI`](FSM%20Context%20-%20Teacher%20Student%20Admin%20Views/src/ContextBasedGUI.java) | Switch between teacher, student, and admin views and try the two-question student quiz. |
| [Iteration Example 1 - Tree Traversal in an Array](Iteration%20Example%201%20-%20Tree%20Traversal%20in%20an%20Array/) | [`Main6`](Iteration%20Example%201%20-%20Tree%20Traversal%20in%20an%20Array/src/Main6.java) | Print preorder, inorder, and postorder traversals of a binary tree stored in an array. |
| [Iteration Example 2 - Tree Traversal GUI](Iteration%20Example%202%20-%20Tree%20Traversal%20GUI/) | [`Main7`](Iteration%20Example%202%20-%20Tree%20Traversal%20GUI/src/Main7.java) | Draw the tree and show the rule and visit order for each traversal. |
| [Iteration Example 2 - Tree Traversal GUI-2](Iteration%20Example%202%20-%20Tree%20Traversal%20GUI-2/) | [`Main8`](Iteration%20Example%202%20-%20Tree%20Traversal%20GUI-2/src/Main8.java) | Compare the version that exposes the tree as a public field. See the note below. |
| [HeapifyGUI](HeapifyGUI/) | [`Main5`](HeapifyGUI/src/Main5.java) | Step through the comparisons and swaps that turn an array into a min-heap. |
| [Speech2TextPython OOP Example Mamoun](Speech2TextPython%20OOP%20Example%20Mamoun/) | Python notebooks | List microphones, record a five-second audio clip, and transcribe speech. |
| [Web Service add two numbers with Text](Web%20Service%20add%20two%20numbers%20with%20Text/) | [Flask notebook](Web%20Service%20add%20two%20numbers%20with%20Text/Adding2NumbersWith%20Message.ipynb) | Send two numbers and a message to a Flask endpoint and get their sum and a timestamped reply. |

Every class name in the repo is unique (`Main`, `Main1`, `Main2`, ...), so all examples can be open in VS Code at once.

**Iteration Example 2** — [GUI](Iteration%20Example%202%20-%20Tree%20Traversal%20GUI/) reads the letters through a getter, `TreeData1.getTree()`. In [GUI-2](Iteration%20Example%202%20-%20Tree%20Traversal%20GUI-2/), [TreeData2.java](Iteration%20Example%202%20-%20Tree%20Traversal%20GUI-2/src/TreeData2.java) exposes a public field, so [BinaryTreeGUI1.java](Iteration%20Example%202%20-%20Tree%20Traversal%20GUI-2/src/BinaryTreeGUI1.java) reads `TreeData2.tree`. The original GUI-2 file still called the missing getter and did not compile; that line is fixed.

## Develop a Java application for Two-Dimensional Array Operations and Matrix Processing

- [Assignment.pdf](Assignment.pdf) describes the five operations and shows how to calculate each result.
- [MatrixProcessingExample1](MatrixProcessingExample1/) includes the Java source and instructions for running the example.
- [Week 16 solution](../18%20-%20Week%2016%20-%20Final%20Week/Develop%20a%20Java%20application%20for%20Two-Dimensional%20Array%20Operations%20and%20Matrix%20Processing/) runs the assignment examples and accepts custom matrices.
