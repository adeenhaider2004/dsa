# DSA — Data Structures & Algorithms

Graded programming assignment covering six core DSA topics. Each topic contains brute-force and optimal Java solutions for LeetCode problems, committed separately following Conventional Commits guidelines.

---

## Repository Structure

```
dsa/
├── arrays-strings/
│   ├── brute/      ← brute-force solutions
│   ├── optimal/    ← optimised solutions
│   └── README.md
├── hash-tables/
│   ├── brute/
│   ├── optimal/
│   └── README.md
├── two-pointers/
│   ├── brute/
│   ├── optimal/
│   └── README.md
├── binary-trees/
│   ├── brute/
│   ├── optimal/
│   └── README.md
├── linked-lists/
│   ├── brute/
│   ├── optimal/
│   └── README.md
├── heaps/
│   ├── brute/
│   ├── optimal/
│   └── README.md
└── README.md  ← this file
```

---

## Topic Index

| Topic | Problems | Folder |
|-------|----------|--------|
| Arrays & Strings | 5 problems | [arrays-strings/](./arrays-strings/) |
| Hash Tables | 5 problems | [hash-tables/](./hash-tables/) |
| Two Pointers | 3 problems | [two-pointers/](./two-pointers/) |
| Binary Trees | 7 problems | [binary-trees/](./binary-trees/) |
| Linked Lists | 3 problems | [linked-lists/](./linked-lists/) |
| Heaps | 3 problems | [heaps/](./heaps/) |

---

## Conventions

- All solutions written in **Java**
- File naming: `ProblemNameBrute.java` / `ProblemNameOptimal.java`
- Every file contains one `public class` with a `main()` method printing sample output
- Big-O noted at the top of every file
- One commit per solution following Conventional Commits format

---

## How to Run Any Solution

```bash
# Navigate to the relevant folder
cd arrays-strings/brute

# Compile and run
javac FindClosestNumberToZeroBrute.java
java FindClosestNumberToZeroBrute
```
