// Time Complexity:  O(n log n + m) - sorting is O(n log n), then compare first & last O(m)
// Space Complexity: O(1) - no extra space beyond sorting overhead

import java.util.Arrays;

public class LongestCommonPrefixOptimal {

    /**
     * Optimal: Sort the array lexicographically, then only compare the FIRST and LAST strings.
     * Key insight: after sorting, the most different strings end up at the two extremes.
     * The common prefix of all strings must be a prefix of both the first and last.
     */
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        Arrays.sort(strs); // sort lexicographically

        String first = strs[0];
        String last  = strs[strs.length - 1];

        int i = 0;
        // Find how many leading characters first and last share
        while (i < first.length() && i < last.length() && first.charAt(i) == last.charAt(i)) {
            i++;
        }

        return first.substring(0, i); // common prefix
    }

    public static void main(String[] args) {
        LongestCommonPrefixOptimal sol = new LongestCommonPrefixOptimal();

        String[] strs1 = {"flower", "flow", "flight"};
        System.out.println(sol.longestCommonPrefix(strs1)); // Expected: "fl"

        String[] strs2 = {"dog", "racecar", "car"};
        System.out.println(sol.longestCommonPrefix(strs2)); // Expected: ""
    }
}
