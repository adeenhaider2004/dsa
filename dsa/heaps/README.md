# Heaps (Priority Queues)

A heap is a complete binary tree satisfying the heap property: a min-heap has the smallest element at the root. Heaps give O(log n) insertion/deletion and O(1) peek. In Java, `PriorityQueue<Integer>` is a min-heap by default; for a max-heap use `Collections.reverseOrder()`. Heaps excel at "top K" and "running median" problems.

---

## Problem List

| # | Problem | Difficulty | LeetCode |
|---|---------|------------|----------|
| 1 | Last Stone Weight | Easy | [Link](https://leetcode.com/problems/last-stone-weight/) |
| 2 | Kth Largest Element in Array | Medium | [Link](https://leetcode.com/problems/kth-largest-element-in-an-array/) |
| 3 | Top K Frequent Elements | Medium | [Link](https://leetcode.com/problems/top-k-frequent-elements/) |

---

## Approach

**Last Stone Weight:** The brute force sorts the list on every round to find the two heaviest — O(n² log n). The optimal max-heap (simulated by negating values in Java's min-heap) gives O(log n) per poll/offer, making the total O(n log n).

**Kth Largest Element:** The brute force sorts the entire array and indexes in — O(n log n). The optimal min-heap of size k keeps only the k largest elements: each new element potentially evicts the smallest in the heap, and the root after all elements are processed is the k-th largest — O(n log k) time, O(k) space.

**Top K Frequent Elements:** The brute force counts frequencies with a HashMap then sorts all entries by count — O(n log n). The optimal approach uses the same HashMap for frequencies but then applies a min-heap of size k keyed by frequency, only ever keeping the top-k most frequent elements — O(n log k) time, O(n) space.

---

## Complexity Table

| Problem | Brute Time | Brute Space | Optimal Time | Optimal Space |
|---------|-----------|-------------|--------------|---------------|
| Last Stone Weight | O(n² log n) | O(n) | O(n log n) | O(n) |
| Kth Largest Element | O(n log n) | O(1) | O(n log k) | O(k) |
| Top K Frequent Elements | O(n log n) | O(n) | O(n log k) | O(n) |

---

## How to Run

```bash
javac LastStoneWeightBrute.java && java LastStoneWeightBrute
javac LastStoneWeightOptimal.java && java LastStoneWeightOptimal
javac KthLargestElementInAnArrayBrute.java && java KthLargestElementInAnArrayBrute
javac KthLargestElementInAnArrayOptimal.java && java KthLargestElementInAnArrayOptimal
javac TopKFrequentElementsBrute.java && java TopKFrequentElementsBrute
javac TopKFrequentElementsOptimal.java && java TopKFrequentElementsOptimal
```
