# Hash Tables

Hash tables provide O(1) average-case insertion, deletion, and lookup. They are ideal whenever you need frequency counting, fast membership testing, or grouping. In Java, use `HashMap<K,V>` for key-value pairs and `HashSet<E>` for membership testing.

---

## Problem List

| # | Problem | Difficulty | LeetCode |
|---|---------|------------|----------|
| 1 | Contains Duplicate | Easy | [Link](https://leetcode.com/problems/contains-duplicate/) |
| 2 | Two Sum | Easy | [Link](https://leetcode.com/problems/two-sum/) |
| 3 | Maximum Number of Balloons | Easy | [Link](https://leetcode.com/problems/maximum-number-of-balloons/) |
| 4 | Valid Anagram | Easy | [Link](https://leetcode.com/problems/valid-anagram/) |
| 5 | Group Anagrams | Medium | [Link](https://leetcode.com/problems/group-anagrams/) |

---

## Approach

**Contains Duplicate:** The brute force sorts the array and checks adjacent elements — O(n log n). The optimal approach uses a HashSet; as we iterate, if the element is already in the set we immediately return true — O(n) with early termination.

**Two Sum:** The brute force checks every pair — O(n²). The optimal one-pass HashMap approach stores each element's index as we go; for each new element we check if its complement (target − num) already exists in the map — O(n).

**Maximum Number of Balloons:** The brute force manually tallies each required character using if-else. The optimal approach uses a HashMap for general frequency counting, then computes floor divisions for `l` and `o` (which each appear twice in "balloon") — both O(n).

**Valid Anagram:** The brute force sorts both strings and compares — O(n log n). The optimal approach uses a 26-element frequency array: increment for `s`, decrement for `t`. If all values are zero at the end, they are anagrams — O(n) time, O(1) space.

**Group Anagrams:** The brute force compares every pair of strings after sorting them — O(n²×k). The optimal approach sorts each word as a canonical key in a HashMap; all anagrams share the same key and group together naturally — O(n×k log k).

---

## Complexity Table

| Problem | Brute Time | Brute Space | Optimal Time | Optimal Space |
|---------|-----------|-------------|--------------|---------------|
| Contains Duplicate | O(n log n) | O(1) | O(n) | O(n) |
| Two Sum | O(n²) | O(1) | O(n) | O(n) |
| Max Balloons | O(n) | O(1) | O(n) | O(1) |
| Valid Anagram | O(n log n) | O(n) | O(n) | O(1) |
| Group Anagrams | O(n²×k) | O(n×k) | O(n×k log k) | O(n×k) |

---

## How to Run

```bash
javac ContainsDuplicateBrute.java && java ContainsDuplicateBrute
javac ContainsDuplicateOptimal.java && java ContainsDuplicateOptimal
javac TwoSumBrute.java && java TwoSumBrute
javac TwoSumOptimal.java && java TwoSumOptimal
javac MaximumNumberOfBalloonsBrute.java && java MaximumNumberOfBalloonsBrute
javac MaximumNumberOfBalloonsOptimal.java && java MaximumNumberOfBalloonsOptimal
javac ValidAnagramBrute.java && java ValidAnagramBrute
javac ValidAnagramOptimal.java && java ValidAnagramOptimal
javac GroupAnagramsBrute.java && java GroupAnagramsBrute
javac GroupAnagramsOptimal.java && java GroupAnagramsOptimal
```
