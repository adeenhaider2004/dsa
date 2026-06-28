# Binary Trees

Binary trees underpin search, sorting, and hierarchical data. Key traversal strategies are DFS (inorder, preorder, postorder) and BFS (level-order). BST invariant: left < root < right. Tries are prefix trees used for autocomplete and spell-check.

---

## Problem List

| # | Problem | Difficulty | LeetCode |
|---|---------|------------|----------|
| 1 | Invert Binary Tree | Easy | [Link](https://leetcode.com/problems/invert-binary-tree/) |
| 2 | Maximum Depth of Binary Tree | Easy | [Link](https://leetcode.com/problems/maximum-depth-of-binary-tree/) |
| 3 | Kth Smallest Element in a BST | Medium | [Link](https://leetcode.com/problems/kth-smallest-element-in-a-bst/) |
| 4 | Diameter of Binary Tree | Easy | [Link](https://leetcode.com/problems/diameter-of-binary-tree/) |
| 5 | Validate Binary Search Tree | Medium | [Link](https://leetcode.com/problems/validate-binary-search-tree/) |
| 6 | Implement Trie (Prefix Tree) | Medium | [Link](https://leetcode.com/problems/implement-trie-prefix-tree/) |
| 7 | Minimum Absolute Difference in BST | Easy | [Link](https://leetcode.com/problems/minimum-absolute-difference-in-bst/) |

---

## Approach

**Invert Binary Tree:** The brute force uses iterative BFS with a queue, swapping children at each node. The optimal recursive DFS is more elegant: invert left and right subtrees first, then swap them — O(n) time, O(h) space where h is the tree height.

**Maximum Depth:** The brute force uses BFS, counting levels. The optimal recursive DFS computes depth as `1 + max(leftDepth, rightDepth)`, bottoming out at null nodes — O(n) time, O(h) stack space.

**Kth Smallest in BST:** The brute force collects all values via inorder traversal and indexes into the list — O(n) time and space. The optimal iterative inorder uses a stack and stops exactly at the k-th node — O(k) time, O(h) space.

**Diameter of Binary Tree:** The brute force recomputes subtree heights for every node separately — O(n²). The optimal single DFS pass computes height and updates the global diameter simultaneously at each node — O(n).

**Validate BST:** The brute force collects an inorder list and checks it is strictly increasing — O(n). The optimal DFS with min/max bounds propagated downward validates the global BST invariant in a single pass without extra storage — O(n) time, O(h) space.

**Implement Trie:** The brute force stores all words in an ArrayList and uses `startsWith` on each string — O(n×L) per query. The optimal Trie structure with TrieNode children arrays handles insert, search, and startsWith in O(L) where L is the word length.

**Minimum Absolute Difference in BST:** The brute force collects all values and compares all adjacent pairs — O(n). The optimal approach uses a `prev` pointer during inorder traversal, computing the difference on-the-fly without storing all values — O(n) time, O(h) space.

---

## Complexity Table

| Problem | Brute Time | Brute Space | Optimal Time | Optimal Space |
|---------|-----------|-------------|--------------|---------------|
| Invert Binary Tree | O(n) | O(n) | O(n) | O(h) |
| Maximum Depth | O(n) | O(n) | O(n) | O(h) |
| Kth Smallest in BST | O(n) | O(n) | O(k) | O(h) |
| Diameter of Binary Tree | O(n²) | O(h) | O(n) | O(h) |
| Validate BST | O(n) | O(n) | O(n) | O(h) |
| Implement Trie | O(n×L) per query | O(n×L) | O(L) per op | O(n×L) |
| Min Abs Diff in BST | O(n²) | O(n) | O(n) | O(h) |

---

## How to Run

```bash
javac InvertBinaryTreeBrute.java && java InvertBinaryTreeBrute
javac InvertBinaryTreeOptimal.java && java InvertBinaryTreeOptimal
javac MaximumDepthOfBinaryTreeBrute.java && java MaximumDepthOfBinaryTreeBrute
javac MaximumDepthOfBinaryTreeOptimal.java && java MaximumDepthOfBinaryTreeOptimal
javac KthSmallestElementInABSTBrute.java && java KthSmallestElementInABSTBrute
javac KthSmallestElementInABSTOptimal.java && java KthSmallestElementInABSTOptimal
javac DiameterOfBinaryTreeBrute.java && java DiameterOfBinaryTreeBrute
javac DiameterOfBinaryTreeOptimal.java && java DiameterOfBinaryTreeOptimal
javac ValidateBinarySearchTreeBrute.java && java ValidateBinarySearchTreeBrute
javac ValidateBinarySearchTreeOptimal.java && java ValidateBinarySearchTreeOptimal
javac ImplementTriePrefixTreeBrute.java && java ImplementTriePrefixTreeBrute
javac ImplementTriePrefixTreeOptimal.java && java ImplementTriePrefixTreeOptimal
javac MinimumAbsoluteDifferenceInBSTBrute.java && java MinimumAbsoluteDifferenceInBSTBrute
javac MinimumAbsoluteDifferenceInBSTOptimal.java && java MinimumAbsoluteDifferenceInBSTOptimal
```
