// Time Complexity:  O(n log n) - sorting both strings
// Space Complexity: O(n) - char arrays from toCharArray()

import java.util.Arrays;

public class ValidAnagramBrute {

    /**
     * Brute Force: Sort both strings. If they are anagrams, their sorted forms
     * will be identical. Simple and correct, but O(n log n) due to sorting.
     */
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false; // anagrams must be same length

        char[] sArr = s.toCharArray();
        char[] tArr = t.toCharArray();

        Arrays.sort(sArr); // sort both
        Arrays.sort(tArr);

        return Arrays.equals(sArr, tArr); // compare sorted arrays
    }

    public static void main(String[] args) {
        ValidAnagramBrute sol = new ValidAnagramBrute();

        System.out.println(sol.isAnagram("anagram", "nagaram")); // Expected: true
        System.out.println(sol.isAnagram("rat", "car"));         // Expected: false
    }
}
