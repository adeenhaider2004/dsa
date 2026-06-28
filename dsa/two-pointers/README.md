# Two Pointers

The two-pointer technique uses two indices that move toward or away from each other to reduce nested loops from O(n²) to O(n). Commonly used on sorted arrays, palindrome checks, and container/area problems.

---

## Problem List

| # | Problem | Difficulty | LeetCode |
|---|---------|------------|----------|
| 1 | Reverse String | Easy | [Link](https://leetcode.com/problems/reverse-string/) |
| 2 | Valid Palindrome | Easy | [Link](https://leetcode.com/problems/valid-palindrome/) |
| 3 | Container With Most Water | Medium | [Link](https://leetcode.com/problems/container-with-most-water/) |

---

## Approach

**Reverse String:** The brute force copies characters into a temporary array in reverse then copies back — O(n) time but O(n) extra space. The optimal two-pointer approach swaps characters from both ends moving inward simultaneously — O(n) time, O(1) space.

**Valid Palindrome:** The brute force strips non-alphanumeric characters, lowercases, and compares the cleaned string to its reverse — O(n) time but O(n) extra space. The optimal approach applies two pointers directly on the original string, skipping non-alphanumeric characters and comparing in-place — O(n) time, O(1) space.

**Container With Most Water:** The brute force evaluates every pair of lines — O(n²). The optimal greedy two-pointer approach starts with the widest possible container (pointers at both ends) and always moves the pointer at the shorter wall inward, since moving the taller one can only reduce area. This gives O(n) in a single pass.

---

## Complexity Table

| Problem | Brute Time | Brute Space | Optimal Time | Optimal Space |
|---------|-----------|-------------|--------------|---------------|
| Reverse String | O(n) | O(n) | O(n) | O(1) |
| Valid Palindrome | O(n) | O(n) | O(n) | O(1) |
| Container With Most Water | O(n²) | O(1) | O(n) | O(1) |

---

## How to Run

```bash
javac ReverseStringBrute.java && java ReverseStringBrute
javac ReverseStringOptimal.java && java ReverseStringOptimal
javac ValidPalindromeBrute.java && java ValidPalindromeBrute
javac ValidPalindromeOptimal.java && java ValidPalindromeOptimal
javac ContainerWithMostWaterBrute.java && java ContainerWithMostWaterBrute
javac ContainerWithMostWaterOptimal.java && java ContainerWithMostWaterOptimal
```
