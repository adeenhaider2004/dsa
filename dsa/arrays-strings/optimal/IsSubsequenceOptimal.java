// Time Complexity:  O(n + m) - single pass over both strings with two independent pointers
// Space Complexity: O(1) - only two integer pointers

public class IsSubsequenceOptimal {

    /**
     * Optimal: Two-pointer approach.
     * Pointer i walks through s, pointer j walks through t.
     * Advance i only when characters match; always advance j.
     * If i reaches s.length(), all characters matched in order.
     */
    public boolean isSubsequence(String s, String t) {
        int i = 0; // pointer for s
        int j = 0; // pointer for t

        while (i < s.length() && j < t.length()) {
            if (s.charAt(i) == t.charAt(j)) {
                i++; // matched one character in s, move forward
            }
            j++; // always advance through t
        }

        return i == s.length(); // true if all of s was matched
    }

    public static void main(String[] args) {
        IsSubsequenceOptimal sol = new IsSubsequenceOptimal();

        System.out.println(sol.isSubsequence("ace", "abcde")); // Expected: true
        System.out.println(sol.isSubsequence("aec", "abcde")); // Expected: false
        System.out.println(sol.isSubsequence("", "abcde"));    // Expected: true (empty is subsequence)
    }
}
