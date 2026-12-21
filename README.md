# DSA with Java

[![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)](https://www.java.com/)
[![Data Structures](https://img.shields.io/badge/Data-Structures-blue)](#-curriculum)
[![Algorithms](https://img.shields.io/badge/Algorithms-purple)](#-curriculum)
[![Problems](https://img.shields.io/badge/Java%20Programs-274-green)](#-repository-statistics)
[![Contributions](https://img.shields.io/badge/Contributions-Welcome-orange)](#-contributing)

> A structured collection of Data Structures and Algorithms programs written in Java, from programming fundamentals and OOP to advanced trees, graphs, dynamic programming, hashing, and segment trees.

This repository is designed for **daily DSA practice**, **college examinations**, **coding interviews**, and anyone who wants to learn algorithms through executable Java examples.

---

## Table of Contents

- [Why This Repository](#-why-this-repository)
- [Repository Statistics](#-repository-statistics)
- [Curriculum](#-curriculum)
- [Learning Roadmap](#-learning-roadmap)
- [Getting Started](#-getting-started)
- [Running a Program](#-running-a-program)
- [Complexity Guide](#-complexity-guide)
- [Repository Structure](#-repository-structure)
- [Practice Strategy](#-practice-strategy)
- [Contributing](#-contributing)
- [Author](#-author)

---

## Why This Repository

- Covers fundamental Java concepts and core DSA topics.
- Uses one topic per folder for easy navigation.
- Includes complete, runnable examples instead of pseudocode-only explanations.
- Demonstrates both data structures and the algorithms that operate on them.
- Progresses from simple patterns and recursion to advanced graph and DP problems.
- Suitable for learners who want to compare approaches, trace code, and practice interviews.

---

## Repository Statistics

| Metric | Value |
|---|---:|
| Java source files | **274** |
| Main topic folders | **34** |
| Primary language | Java |
| Course style | Lecture-based, topic-oriented |

The repository contains examples across arrays, strings, bit manipulation, object-oriented programming, recursion, divide and conquer, backtracking, linked lists, stacks, queues, greedy algorithms, trees, heaps, hashing, tries, graphs, dynamic programming, and segment trees.

---

## Curriculum

| Lecture / Folder | Topic | Core concepts and examples |
|---|---|---|
| [lec_13_twoDarray](./lec_13_twoDarray) | 2D Arrays | Diagonal sum, spiral matrix, sorted matrix search |
| [lec_15_string](./lec_15_string) | Strings | Concatenation, indexing, substrings, palindromes, string compression, StringBuilder |
| [lec_16_bit_manupulation](./lec_16_bit_manupulation) | Bit Manipulation | AND, OR, XOR, complements, shifts, bit operations, fast exponentiation |
| [lec_17_class_object](./lec_17_class_object) | OOP | Classes, objects, constructors, inheritance, polymorphism, abstraction, encapsulation, interfaces |
| [lec_18_recurtion](./lec_18_recurtion) | Recursion | Factorial, Fibonacci, search, sorting, tiling, string duplicates, friend pairing |
| [lec_19_divide_conquer](./lec_19_divide_conquer) | Divide and Conquer | Linear/binary search, merge sort, quick sort, selection/insertion/bubble sort |
| [lec_20_time&spaceComplexity](./lec_20_time&spaceComplexity) | Complexity | Time and space complexity concepts |
| [lec_22_backtracing](./lec_22_backtracing) | Backtracking | N-Queens, permutations, Sudoku, grid ways |
| [Lec_23_arraylist](./Lec_23_arraylist) | ArrayList | Operations, multidimensional ArrayLists, container problem, pair sums, sorting |
| [lec_24_linklist_part_1](./lec_24_linklist_part_1) | Linked List I | Add/delete/search, size, reverse, palindrome, remove Nth node |
| [lec_24linklist_part_2](./lec_24linklist_part_2) | Linked List II | Doubly linked list, cycle detection/removal, merge, reverse, zigzag |
| [lec_25_Stack](./lec_25_Stack) | Stack I | Stack basics, Java Collections Framework, linked-list stack, practice problems |
| [lec_26_stack](./lec_26_stack) | Stack II | Valid parentheses, duplicate parentheses, largest rectangle in histogram |
| [lec_27_queues](./lec_27_queues) | Queues | Queue operations, circular queue, deque, queue using stacks, interleaving |
| [lec_28_greedy_algo](./lec_28_greedy_algo) | Greedy Algorithms | Activity selection, knapsack, coins, job sequencing, pair chaining |
| [lec_29_BinaryTree](./lec_29_BinaryTree) | Binary Trees I | Construction, traversal, height, node count, sum of nodes |
| [lec_31_binaryTree_2](./lec_31_binaryTree_2) | Binary Trees II | Diameter, K-th level, ancestors, LCA, minimum distance, top view |
| [lec_33_BST](./lec_33_BST) | Binary Search Trees | Search, insertion, deletion, mirror BST, range queries |
| [lec_35_Heap](./lec_35_Heap) | Heaps / Priority Queues | Heap operations, heap sort, K largest/smallest, sliding window maximum |
| [lec_36_hashing](./lec_36_hashing) | Hashing | HashMap, HashSet, LinkedHashMap/Set, TreeMap/Set, anagrams, subarrays |
| [lec_37_Tries](./lec_37_Tries) | Tries | Insert/search, prefix problems, longest prefix, unique substrings, word break |
| [lec_38_graphs_part_1](./lec_38_graphs_part_1) | Graphs I | Adjacency list, BFS, DFS, paths, connected components |
| [lec_39_graphs_part_2](./lec_39_graphs_part_2) | Graphs II | Cycle detection, topological sorting, bipartite graphs |
| [lec_40_graphs_part_3](./lec_40_graphs_part_3) | Graphs III | Dijkstra, source-to-destination paths, topological sorting using BFS |
| [lec_41_graphs_part_4](./lec_41_graphs_part_4) | Graphs IV | Bellman-Ford and Prim's algorithms |
| [lec_42_graphs_part_5](./lec_42_graphs_part_5) | Graphs V | Disjoint Set, Kruskal, flood fill, connected cities |
| [lec_43_graphs_part_6](./lec_43_graphs_part_6) | Graphs VI | Tarjan, articulation points, Kosaraju, strongly connected components |
| [lec_44_Dynamic_Programming_part_1](./lec_44_Dynamic_Programming_part_1) | Dynamic Programming I | Fibonacci, recursion, memoization, tabulation |
| [lec_45_DP_part_2](./lec_45_DP_part_2) | Dynamic Programming II | 0/1 knapsack, unbounded knapsack, target sum |
| [lec_46_DP_part_3_Que](./lec_46_DP_part_3_Que) | DP Practice I | Coin change, LCS, rod cutting |
| [lec_47_DP_part_4_Que](./lec_47_DP_part_4_Que) | DP Practice II | Edit distance, common substring, longest increasing subsequence |
| [lec_48_DP_part_5_Que](./lec_48_DP_part_5_Que) | DP Practice III | Catalan numbers, count BSTs, mountain ranges, wildcard matching |
| [lec_49_DP_part_6](./lec_49_DP_part_6) | DP Practice IV | Matrix chain multiplication, minimum jumps, partition difference |
| [lec_50_SegmentTree](./lec_50_SegmentTree) | Segment Trees | Segment tree construction and range maximum queries |
| [mcq_Questions](./mcq_Questions) | MCQ Practice | Java and DSA multiple-choice practice problems |

---

## Learning Roadmap

```mermaid
flowchart LR
    A[Java Fundamentals] --> B[OOP]
    B --> C[Arrays and Strings]
    C --> D[Recursion and Divide & Conquer]
    D --> E[Backtracking]
    E --> F[Linear Data Structures]
    F --> G[Trees and Heaps]
    G --> H[Hashing and Tries]
    H --> I[Graphs]
    I --> J[Greedy Algorithms]
    J --> K[Dynamic Programming]
    K --> L[Segment Trees]
```

### Recommended Practice Order

1. Start with strings, arrays, bit manipulation, and basic OOP.
2. Learn recursion by tracing the call stack and base cases.
3. Study sorting and searching before moving to data structures.
4. Build stacks and queues from arrays and linked lists.
5. Understand tree traversals before binary search trees and heaps.
6. Learn hash maps, sets, tries, and their average versus worst-case behavior.
7. Master BFS/DFS before weighted graph algorithms.
8. Solve dynamic programming problems by:
   - identifying state,
   - defining the recurrence,
   - choosing recursion or tabulation,
   - optimizing space when possible.

---

## Getting Started

### Prerequisites

- Java JDK 8 or newer
- A terminal or IDE:
  - VS Code
  - IntelliJ IDEA
  - Eclipse
- Git

Verify your Java installation:

```bash
java -version
javac -version
```

### Clone the Repository

```bash
git clone https://github.com/Sanjana-dev-AI/DSA.git
cd DSA
```

> Replace the URL if you are using a fork.

---

## Running a Program

Most files are standalone Java programs and do not use packages or an external build system.

### VS Code or IntelliJ

1. Open the repository in an IDE.
2. Browse to the topic folder.
3. Open a Java file.
4. Run the file containing the `main` method.

### Terminal Example

Compile one file on Windows PowerShell:

```powershell
javac -d out ".\lec_44_Dynamic_Programming_part_1\Fib.java"
java -cp out Fib
```

Compile a complete topic folder:

```powershell
javac -d out ".\lec_44_Dynamic_Programming_part_1\*.java"
```

On Linux or macOS:

```bash
javac -d out lec_44_Dynamic_Programming_part_1/*.java
java -cp out Fib
```

Replace `Fib.java` and `Fib` with the file or public class you want to run.

---

## Complexity Guide

Use the following table as a quick reference. Exact complexity depends on the implementation.

| Operation | Array | Linked List | Stack / Queue | Hash Table | BST (average) | Heap |
|---|---:|---:|---:|---:|---:|---:|
| Search | O(n) | O(n) | O(n) | O(1) | O(log n) | O(n) |
| Insert | O(n) | O(1) at head | O(1) | O(1) | O(log n) | O(log n) |
| Delete | O(n) | O(1) with node reference | O(1) | O(1) | O(log n) | O(log n) |

### Core Big-O Rules

- `O(1)` — constant time
- `O(log n)` — logarithmic time
- `O(n)` — linear time
- `O(n log n)` — efficient divide and conquer
- `O(n²)` — nested iteration
- `O(2ⁿ)` — exponential branching

Space complexity includes recursive call stacks, auxiliary arrays, maps, sets, queues, and output storage.

---

## Repository Structure

```text
DSA/
├── lec_13_twoDarray/
├── lec_15_string/
├── lec_16_bit_manupulation/
├── lec_17_class_object/
├── lec_18_recurtion/
├── lec_19_divide_conquer/
├── lec_20_time&spaceComplexity/
├── lec_22_backtracing/
├── Lec_23_arraylist/
├── lec_24_linklist_part_1/
├── lec_24linklist_part_2/
├── lec_25_Stack/
├── lec_26_stack/
├── lec_27_queues/
├── lec_28_greedy_algo/
├── lec_29_BinaryTree/
├── lec_31_binaryTree_2/
├── lec_33_BST/
├── lec_35_Heap/
├── lec_36_hashing/
├── lec_37_Tries/
├── lec_38_graphs_part_1/
├── lec_39_graphs_part_2/
├── lec_40_graphs_part_3/
├── lec_41_graphs_part_4/
├── lec_42_graphs_part_5/
├── lec_43_graphs_part_6/
├── lec_44_Dynamic_Programming_part_1/
├── lec_45_DP_part_2/
├── lec_46_DP_part_3_Que/
├── lec_47_DP_part_4_Que/
├── lec_48_DP_part_5_Que/
├── lec_49_DP_part_6/
├── lec_50_SegmentTree/
├── mcq_Questions/
└── README.md
```

Folder names follow the original lecture/course sequence.

---

## Practice Strategy

For every problem:

1. Read and restate the problem.
2. Identify input constraints.
3. Write expected inputs and edge cases.
4. Build a brute-force solution.
5. Improve it using better data structures or algorithms.
6. Calculate time and space complexity.
7. Test empty input, duplicates, negatives, boundaries, and large values.
8. Explain the solution aloud as if in an interview.

### Useful Edge Cases

- Empty arrays or strings
- A single element
- Duplicate values
- Negative numbers
- Zero
- Very large input sizes
- Disconnected graphs
- Cycles
- Sorted and unsorted input
- Equal or overlapping ranges

---

## Contributing

Contributions are welcome. You can help by adding:

- missing implementations,
- clearer comments,
- edge-case test coverage,
- README improvements,
- beginner-friendly explanations,
- corrected or optimized solutions.

### Contribution Workflow

1. Fork the repository.
2. Create a feature branch:

   ```bash
   git checkout -b add-topic-name
   ```

3. Add or update Java files.
4. Compile and run the relevant program.
5. Commit and push your changes.
6. Open a pull request with:
   - topic and file name,
   - approach,
   - time complexity,
   - space complexity,
   - test examples.

Keep code readable and place related implementations inside the corresponding topic folder.

---

## Author

**Sanjana Chauhan**  
B.Tech in Information Technology  
Java Data Structures and Algorithms Practice

- GitHub: [Sanjana-dev-AI](https://github.com/Sanjana-dev-AI)
- Repository: [DSA](https://github.com/Sanjana-dev-AI/DSA)

---

If this repository helps you learn or revise DSA, consider giving it a star!
