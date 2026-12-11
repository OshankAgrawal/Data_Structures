# Data Structures & Algorithms

<div align="center">

### A collection of classic DSA problems and solutions in **Java** and **Python**

[![GitHub stars](https://img.shields.io/github/stars/OshankAgrawal/Data_Structures?style=for-the-badge&logo=github&color=ffd33d)](https://github.com/OshankAgrawal/Data_Structures/stargazers)
[![GitHub forks](https://img.shields.io/github/forks/OshankAgrawal/Data_Structures?style=for-the-badge&logo=github&color=1f6feb)](https://github.com/OshankAgrawal/Data_Structures/network/members)
[![Issues](https://img.shields.io/github/issues/OshankAgrawal/Data_Structures?style=for-the-badge&logo=github&color=ef476f)](https://github.com/OshankAgrawal/Data_Structures/issues)

**Arrays** · **Strings** · **Linked Lists** · **Searching** · **Sorting**

</div>

---

## ✨ About This Repository

This repository documents my hands-on Data Structures and Algorithms practice. It includes problem solutions, brute-force attempts, optimized approaches, and small experiments written in Java and Python.

> The goal is simple: understand the problem, choose the right data structure, analyze complexity, and write cleaner solutions over time.

---

## 🗂️ Repository Structure

```text
Data_Structures/
├── DSA_JAVA/
│   └── Java array, linked-list, and DSA problems
├── DSA_Python/
│   ├── 00-strings/
│   └── 01-arrays/
│       ├── searching/
│       └── sorting/
└── README.md
```

---

## 🐍 Python Solutions

| Topic | Problem | File |
|:---|:---|:---|
| String | Delete the first occurrence of a word | [`01-delete_a_word.py`](DSA_Python/00-strings/01-delete_a_word.py) |
| String | Remove a word using alternate approaches | [`02-delete_a_word_2.py`](DSA_Python/00-strings/02-delete_a_word_2.py) |
| String | Delete a word using string processing | [`03-delete_a_word_3.py`](DSA_Python/00-strings/03-delete_a_word_3.py) |
| Array | Maximum subarray sum with Kadane's Algorithm | [`01-kadanes_aglorithm.py`](DSA_Python/01-arrays/01-kadanes_aglorithm.py) |
| Array | Maximum sum rectangular submatrix | [`02-2D_kadanes_algorithm.py`](DSA_Python/01-arrays/02-2D_kadanes_algorithm.py) |
| Array | Two Sum problem | [`03-2Sum-problem.py`](DSA_Python/01-arrays/03-2Sum-problem.py) |
| Array | Three Sum problem | [`04-3Sum-problem.py`](DSA_Python/01-arrays/04-3Sum-problem.py) |
| Searching | Linear search | [`01-linear_search.py`](DSA_Python/01-arrays/searching/01-linear_search.py) |
| Searching | Binary search | [`02-binary_search.py`](DSA_Python/01-arrays/searching/02-binary_search.py) |
| Searching | Jump search | [`03-jump_search.py`](DSA_Python/01-arrays/searching/03-jump_search.py) |
| Sorting | Bubble sort in ascending order | [`01-bubble_sort_acs.py`](DSA_Python/01-arrays/sorting/01-bubble_sort_acs.py) |
| Sorting | Bubble sort in descending order | [`02-bubble_sort_dsc.py`](DSA_Python/01-arrays/sorting/02-bubble_sort_dsc.py) |
| Sorting | Selection sort in ascending order | [`03-selection_sort_asc.py`](DSA_Python/01-arrays/sorting/03-selection_sort_asc.py) |

### Run a Python solution

```bash
python3 DSA_Python/01-arrays/01-kadanes_aglorithm.py
```

---

## ☕ Java Solutions

| Problem | File |
|:---|:---|
| Find the nth smallest element | [`kthsmallest.java`](DSA_JAVA/kthsmallest.java) |
| Count smaller elements | [`countSmaller.java`](DSA_JAVA/countSmaller.java) |
| Array LCM | [`arrayLCM.java`](DSA_JAVA/arrayLCM.java) |
| Find duplicates and remove them | [`duplicateRemoval.java`](DSA_JAVA/duplicateRemoval.java) |
| Find intersection of arrays | [`intersectionOfArrays.java`](DSA_JAVA/intersectionOfArrays.java) |
| Find union of arrays | [`unionOfArrays.java`](DSA_JAVA/unionOfArrays.java) |
| Reverse an array | [`reverseArray.java`](DSA_JAVA/reverseArray.java) |
| Rotate an array | [`rotateArray.java`](DSA_JAVA/rotateArray.java) |
| Segregate zeroes and ones | [`segregate_0s_and_1s.java`](DSA_JAVA/segregate_0s_and_1s.java) |
| Segregate even and odd elements | [`segregate_even_odd.java`](DSA_JAVA/segregate_even_odd.java) |
| Sort an array of 0s, 1s, and 2s | [`sort_0s_1s_and_2s.java`](DSA_JAVA/sort_0s_1s_and_2s.java) |
| Convert an array into pendulum shape | [`makeArrayPendulum.java`](DSA_JAVA/makeArrayPendulum.java) |
| Find minimum and maximum | [`minMaxArray.java`](DSA_JAVA/minMaxArray.java) |
| Read array input | [`readarray.java`](DSA_JAVA/readarray.java) |
| Numbers containing 1, 2, and 3 | [`Numbers_Containing_1_2_and_3.java`](DSA_JAVA/Numbers_Containing_1_2_and_3.java) |
| Linked list operations | [`Linked List with all functions`](DSA_JAVA/Linked%20List%20with%20all%20functions) |

### Compile and run a Java solution

```bash
javac DSA_JAVA/reverseArray.java
java reverseArray
```

Some Java files may have small differences in package, class, or entry-point names. Use the class name declared in the selected file.

---

## 🧠 Learning Guide

Before jumping into a solution, try asking:

- What is the input size and expected output?
- Can a nested loop be replaced by a better data structure?
- What is the time and auxiliary space complexity?
- Does the solution handle duplicates, negatives, and empty input?
- Can the result be solved with fewer passes?

Common patterns practiced here include:

- **Sliding boundaries**
- **Prefix and running sums**
- **Hash-based lookup**
- **Kadane's Algorithm**
- **Brute-force to optimized progression**

---

## 🤝 Contributing

Contributions are welcome.

1. Fork the repository.
2. Create a focused branch.
3. Add or improve a solution.
4. Include a short explanation and complexity analysis when practical.
5. Open a pull request.

Please keep file names descriptive and avoid unrelated changes in a pull request.

---

## 🚀 Getting Started

```bash
# Clone the repository
git clone https://github.com/OshankAgrawal/Data_Structures.git

# Move into the project
cd Data_Structures

# Explore the Python solutions
cd DSA_Python
```

---

<div align="center">

**If this repository helps your DSA journey, consider giving it a ⭐!**

Made with curiosity, consistency, and lots of practice.

</div>
