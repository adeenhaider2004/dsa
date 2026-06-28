// Time Complexity:  O(n * m) - compare each character of each string against the first
// Space Complexity: O(m) - storing the prefix (m = length of shortest string)

public class LongestCommonPrefixBrute {

    /**
     * Brute Force: Take the first string as the initial prefix candidate.
     * For every subsequent string, trim the prefix until it matches the start.
     */
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) return "";

        String prefix = strs[0]; // start with the first string as prefix

        for (int i = 1; i < strs.length; i++) {
            // Keep trimming the prefix until current string starts with it
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) return ""; // no common prefix at all
            }
        }

        return prefix;
    }

    public static void main(String[] args) {
        LongestCommonPrefixBrute sol = new LongestCommonPrefixBrute();

        String[] strs1 = {"flower", "flow", "flight"};
        System.out.println(sol.longestCommonPrefix(strs1)); // Expected: "fl"

        String[] strs2 = {"dog", "racecar", "car"};
        System.out.println(sol.longestCommonPrefix(strs2)); // Expected: ""
    }
}
