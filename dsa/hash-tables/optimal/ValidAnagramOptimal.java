// Time Complexity:  O(n) - one pass each to build and verify frequency array
// Space Complexity: O(1) - fixed 26-element array (lowercase English letters only)

public class ValidAnagramOptimal {

    /**
     * Optimal: Use a frequency array of size 26 (one slot per lowercase letter).
     * Increment for characters in s, decrement for characters in t.
     * If all values are 0 at the end, the strings are anagrams.
     */
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;

        int[] freq = new int[26]; // index 0 = 'a', index 25 = 'z'

        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i) - 'a']++; // count up for s
            freq[t.charAt(i) - 'a']--; // count down for t
        }

        // All frequencies must be zero for a valid anagram
        for (int count : freq) {
            if (count != 0) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        ValidAnagramOptimal sol = new ValidAnagramOptimal();

        System.out.println(sol.isAnagram("anagram", "nagaram")); // Expected: true
        System.out.println(sol.isAnagram("rat", "car"));         // Expected: false
    }
}
