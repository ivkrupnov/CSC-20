# Notes from Midterm Exam Review session Zoom and AI Generated

These notes are adapted from the AI-generated Zoom summary of the optional CSC 20 midterm review.

## Questions from the session

- What are the two types of questions that can be asked about a code fragment (output and complexity)?
- Will space complexity be tested on the exam?
- Given in-order and pre-order traversal sequences, how do you reconstruct a binary tree?
- How do you determine the root of a tree from a pre-order traversal sequence?
- How do you handle duplicate values when inserting into a BST?
- What is the dominant term when determining the overall Big-O of a function with multiple terms?
- Can students use Canvas documents or written resources during the exam?

## Time complexity and code output

For each Java fragment, trace what it prints and determine how the running time grows with the input. Check whether the loop terminates. Use the [complexity explorer](Q2%20-%20OComplexityExamplesGUI/) to change the inputs and compare the iteration counts.

| Time complexity | Pattern from the review |
| --- | --- |
| O(1) | A fixed amount of work. |
| O(n) | A loop that visits each of n elements once. |
| O(n²) | Two nested loops that each run n times. |
| O(log n) | A positive counter doubles each iteration, or binary search halves the search interval. |
| O(n log n) | An outer loop runs n times and its inner counter doubles. This bound is also common in efficient comparison sorts. |
| O(log log n) | A counter starts at 2 and repeatedly squares itself until it reaches n. |
| O(⌈n/m⌉) | A loop starts at zero and advances by a positive step m until it reaches n. |
| O(2ⁿ) | The recursive Tower of Hanoi solution. |

When several terms contribute to the running time, keep the fastest-growing term. For example, `n log n + 20n` is O(n log n).

**Will space complexity be on the exam?**

The instructor said the exam would cover only time complexity.

## Binary search trees

In a binary search tree, smaller keys go in the left subtree and larger keys go in the right subtree. The implementation determines whether duplicates go left, go right, or are ignored. The [traversal visualizer](Q1%20-%20Tree%20Traversal%20Visualizer%20GUI%20with%20Quiz/) ignores them.

| Traversal | Visit order | What to look for |
| --- | --- | --- |
| In-order | Left → root → right | The keys of a binary search tree appear in sorted order. |
| Pre-order | Root → left → right | The first key is the root. |
| Post-order | Left → right → root | The last key is the root. |

### Reconstructing a tree

1. Use the pre-order sequence to identify the root (always the first element).
2. Use the in-order sequence to split nodes into left and right subtrees.
3. Recursively apply the same logic to each subtree using the corresponding segment of the pre-order sequence.
4. Once the tree is built, derive the post-order traversal.

### Example from the session

| Step | Keys |
| --- | --- |
| In-order | `11, 22, 28, 47, 63, 67, 85` |
| Pre-order | `28, 11, 22, 85, 67, 63, 47` |
| Root | `28` |
| Left subtree in order | `11, 22` |
| Right subtree in order | `47, 63, 67, 85` |
| Post-order | `22, 11, 47, 63, 67, 85, 28` |

**Is it possible to reconstruct a tree from only one traversal sequence (e.g., in-order alone)?**

For a general binary tree, one traversal alone does not uniquely determine its shape. With distinct keys, in-order and pre-order together determine the tree.

## Trees in arrays

The [array example](../5%20-%20Slides%20and%20PDFs/TreeInAn%20ArrayExample.pdf) stores the root at index 0. For a node at index `n`, the left child is at `2n + 1` and the right child is at `2n + 2`.

For the array `[10, 20, 30, 40, 50, 60, 70]`, the first three nodes have these children.

| Parent | Index | Left child | Right child |
| --- | --- | --- | --- |
| 10 | 0 | 20 at index 1 | 30 at index 2 |
| 20 | 1 | 40 at index 3 | 50 at index 4 |
| 30 | 2 | 60 at index 5 | 70 at index 6 |

**What is the left child index of a node at position 8?**

2 × 8 + 1 = 17. The right child would be at 2 × 8 + 2 = 18.

## Recursion and the Tower of Hanoi

A recursive function calls itself and needs a base case to stop. During tree traversal, a null node is the base case. At each non-null node, the traversal calls itself once for the left subtree and once for the right subtree.

The [Tower of Hanoi](Q4%20-%20Tower%20of%20Hanoi%20-%20TOH/) solution takes exactly `2ⁿ − 1` moves for n disks. Its running time is exponential, O(2ⁿ). The review mentioned two exam questions on this topic.

## Object-oriented programming

The review emphasized recognizing these concepts in code, especially the distinction between encapsulation and abstraction.

- **Polymorphism** lets one method call invoke different implementations depending on the object. In the [Java example](Q6%20-%20PolymorphicExample1/), a dog and a cat each implement `sound()`. A helicopter and a passenger airplane could each implement `fly()`.
- **Encapsulation** controls access to internal data. A bank account can keep its fields private and expose selected operations through public methods.
- **Abstraction** describes what an interface or abstract class offers while leaving implementation details to concrete classes.
- **Inheritance** lets a subclass acquire fields and methods from a parent class.

## Serialization, JSON, and Gson

Serialization converts an object into a format that can be stored or transmitted. Deserialization reads that format back into an object.

| Format | Serialize | Deserialize |
| --- | --- | --- |
| Java binary stream | `ObjectOutputStream` writes an object. | `ObjectInputStream` reads it back. |
| JSON text | Gson converts an object, such as a student record, to JSON. | Gson converts the JSON text back into an object. |

## November 2 midterm procedures

- The hybrid exam used multiple-choice questions in Canvas. Students could also submit hand-drawn tree diagrams on paper.
- Written and printed resources, books, notes, and Canvas documents on a personal computer were allowed.
- Phones, AI tools, search engines, chat, and communication with others were prohibited.
- The instructor could move students to maintain spacing. Students could raise a hand for login issues or emergencies.
- For a suspected error in a question, write the concern on paper and continue without discussing it aloud. Read related questions carefully for clues.
- Bring paper and a pencil for diagrams and scratch work. The instructor planned to bring extra paper and a stapler.

**Can we use Canvas during the exam?**

Yes. Students could read Canvas documents during the exam. The restrictions on chat, AI tools, and search engines still applied.

**Do we need to bring specific materials?**

Bring paper and a pencil for diagrams, along with any useful books, notes, or printed resources.

## Review tasks and resources

- Run the Q2 complexity examples. Predict the output and running time before checking each result.
- Use the Q1 visualizer to insert nodes, step through all three traversals, and practice rebuilding a tree in quiz mode.
- Check the midterm announcement and module on Canvas for exam rules, Java examples, and the array representation handout.
- Review the two tree traversal tasks mentioned in the session. The 10-point task covered the algorithm. The 20-point task covered the Java application, with an optional GUI. The review said the same code could be submitted for both and allowed AI only for GUI generation.
- Practice the child-index formulas, recursion and base cases, Tower of Hanoi, the four OOP concepts, and serialization with Gson and JSON.
- Recognize red-black trees as the data structure behind Java’s `TreeMap` and `TreeSet`.
