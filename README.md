# Java Data Structures and Algorithms Practice

A collection of Java implementations and problem-solving exercises
created while learning and practising **Data Structures and Algorithms
(DSA)**.

This repository contains foundational data-structure implementations,
string and array problems, and coding-challenge solutions. The code is
organised into Java source files by practice area and learning activity.

**Repository:** https://github.com/svsiddartha/java-data-structures

## Repository Contents

  ----------------------------------------------------------------------------------
  File                                           Purpose
  ---------------------------------------------- -----------------------------------
  [`Tree.java`](Tree.java)                       Implementation of a general binary
                                                 tree, including insertion,
                                                 traversal, searching, and deletion
                                                 practice.

  [`Solution.java`](Solution.java)               Binary Search Tree (BST)
                                                 implementation and tree-related
                                                 operations such as insertion,
                                                 height calculation, traversals, top
                                                 view, and level-order traversal.

  [`StringPractice.java`](StringPractice.java)   String problem practice, including
                                                 reversing strings, palindrome
                                                 checking, vowel/consonant counting,
                                                 character frequency, first
                                                 non-repeating character, duplicate
                                                 removal, and anagram-related
                                                 practice.

  [`practice.java`](practice.java)               General problem-solving practice,
                                                 mainly array operations and common
                                                 interview problems.

  [`infosys1.java`](infosys1.java)               Coding-assessment practice,
                                                 including array and
                                                 HashMap/HashSet-based problems and
                                                 common interview patterns.
  ----------------------------------------------------------------------------------

## Topics Practised

### 1. Arrays

Array exercises include: - Finding the second-largest distinct element -
Calculating the difference between sums at even and odd indices -
Rotating an array - Finding the maximum subarray sum using Kadane's
algorithm - Moving zeroes - Finding differences and other array-based
results

### 2. Strings

String exercises include: - Reversing a string - Checking whether a
string is a palindrome - Counting vowels and consonants - Counting
character frequencies with a `HashMap` - Finding a non-repeating
character - Removing duplicate characters while preserving insertion
order with a `LinkedHashMap` - Practising anagram checks and other
string operations

### 3. Binary Trees

`Tree.java` contains a general binary tree implementation. It
demonstrates: - Creating tree nodes - Inserting nodes in level order
using a queue - Preorder traversal - Searching for a value recursively -
Practising node deletion

### 4. Binary Search Trees

`Solution.java` contains BST practice, including: - Recursive
insertion - Calculating tree height - Preorder, inorder, and postorder
traversal methods - Level-order traversal using a queue - Finding the
top view using horizontal distance and a sorted map - Deletion practice

### 5. Hashing and Collections

The repository uses Java Collections to solve problems: - `HashMap` for
counting frequencies - `LinkedHashMap` for maintaining insertion order -
`HashSet` for unique values and efficient membership checks - `Queue`
and `LinkedList` for level-order tree operations - `TreeMap` for ordered
horizontal-distance values

### 6. Greedy and Two-Pointer Patterns

Assessment solutions include problems that use sorting, two pointers,
and greedy decisions, such as pairing people within a limit to calculate
the minimum number of rescue boats.

## File Details

### `Tree.java` --- General Binary Tree

This file builds a binary tree without enforcing the Binary Search Tree
ordering rule.

The `add()` method uses a queue to find the first available child
position, inserting nodes level by level. The class also includes
recursive preorder traversal and recursive search. A deletion method is
included as part of the implementation practice.

**Concepts:** Nodes, references, recursion, queues, breadth-first
traversal, and binary-tree structure.

### `Solution.java` --- Binary Search Tree and Tree Problems

This file contains a `Bst` class with a node structure containing a
value and left/right references.

The implementation includes recursive insertion, height calculation,
preorder traversal, level-order traversal, top-view logic using
horizontal distance, and a deletion attempt.

**Concepts:** BST ordering, recursion, tree height, depth-first
traversal, breadth-first traversal, queues, maps, and horizontal
distance.

### `StringPractice.java` --- String Algorithms
