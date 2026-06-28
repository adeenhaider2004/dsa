# Arrays & Strings

Arrays are the most fundamental data structure — contiguous memory blocks allowing O(1) random access. String problems often reduce to array problems. Key techniques: sliding window, prefix sums, sorting, and in-place manipulation.

---

## Problem List

| # | Problem | Difficulty | LeetCode |
|---|---------|------------|----------|
| 1 | Find Closest Number to Zero | Easy | [Link](https://leetcode.com/problems/find-closest-number-to-zero/) |
| 2 | Is Subsequence | Easy | [Link](https://leetcode.com/problems/is-subsequence/) |
| 3 | Summary Ranges | Easy | [Link](https://leetcode.com/problems/summary-ranges/) |
| 4 | Longest Common Prefix | Easy | [Link](https://leetcode.com/problems/longest-common-prefix/) |
| 5 | Best Time to Buy and Sell Stock | Easy | [Link](https://leetcode.com/problems/best-time-to-buy-and-sell-stock/) |

---

## Approach

**Find Closest Number to Zero:** The brute force performs a linear scan tracking the minimum absolute value. The optimal approach combines the absolute value check and the tie-breaking rule (positive wins when distances are equal) into a single clean condition, still O(n) but with fewer branches.

**Is Subsequence:** The brute force uses nested loops to find each character of `s` within `t`, leading to O(n×m). The optimal two-pointer approach advances both pointers independently in a single pass — O(n+m) — matching characters in `s` as they appear in `t`.

**Summary Ranges:** The brute force marks visited elements and checks consecutive pairs, roughly O(n²). The optimal approach uses a single `start` pointer: extend the current range while elements are consecutive, then close and record the range — O(n) total.

**Longest Common Prefix:** The brute force repeatedly trims the prefix until each string starts with it. The optimal approach sorts the array lexicographically (O(n log n)), then compares only the first and last strings — the maximum divergence in the sorted array — to find the common prefix in O(m) time.

**Best Time to Buy and Sell Stock:** The brute force checks every buy/sell pair — O(n²). The optimal single-pass approach tracks the running minimum price seen so far; at each step, compute profit if sold today and update the maximum — O(n).

---

## Complexity Table

| Problem | Brute Time | Brute Space | Optimal Time | Optimal Space |
|---------|-----------|-------------|--------------|---------------|
| Find Closest to Zero | O(n) | O(1) | O(n) | O(1) |
| Is Subsequence | O(n×m) | O(1) | O(n+m) | O(1) |
| Summary Ranges | O(n²) | O(n) | O(n) | O(n) |
| Longest Common Prefix | O(n×m) | O(m) | O(n log n + m) | O(1) |
| Buy & Sell Stock | O(n²) | O(1) | O(n) | O(1) |

---

## How to Run

```bash
# Compile
javac FindClosestNumberToZeroBrute.java
javac FindClosestNumberToZeroOptimal.java

# Run
java FindClosestNumberToZeroBrute
java FindClosestNumberToZeroOptimal

# Repeat for each file:
javac IsSubsequenceBrute.java && java IsSubsequenceBrute
javac IsSubsequenceOptimal.java && java IsSubsequenceOptimal
javac SummaryRangesBrute.java && java SummaryRangesBrute
javac SummaryRangesOptimal.java && java SummaryRangesOptimal
javac LongestCommonPrefixBrute.java && java LongestCommonPrefixBrute
javac LongestCommonPrefixOptimal.java && java LongestCommonPrefixOptimal
javac BestTimeToBuyAndSellStockBrute.java && java BestTimeToBuyAndSellStockBrute
javac BestTimeToBuyAndSellStockOptimal.java && java BestTimeToBuyAndSellStockOptimal
```
