// Time Complexity:  O(n * k log k) - sort each string of length k as the map key
// Space Complexity: O(n * k) - HashMap stores all strings

import java.util.*;

public class GroupAnagramsOptimal {

    /**
     * Optimal: Use a HashMap where the key is the sorted version of each word.
     * All anagrams share the same sorted form, so they naturally group together.
     * One pass over the array — no pairwise comparison needed.
     */
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> map = new HashMap<>();

        for (String str : strs) {
            // Sort the characters to create a canonical anagram key
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            String key = new String(chars); // e.g., "eat" → "aet"

            // Add the original string to its anagram group
            map.computeIfAbsent(key, k -> new ArrayList<>()).add(str);
        }

        return new ArrayList<>(map.values());
    }

    public static void main(String[] args) {
        GroupAnagramsOptimal sol = new GroupAnagramsOptimal();

        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(sol.groupAnagrams(strs));
        // Expected: [["eat","tea","ate"],["tan","nat"],["bat"]]
    }
}
