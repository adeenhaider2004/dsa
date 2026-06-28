// Time Complexity:  O(n^2 * k) - compare every pair of strings, each comparison O(k)
// Space Complexity: O(n * k) - storing the grouped result

import java.util.*;

public class GroupAnagramsBrute {

    /**
     * Brute Force: For each string, check every other string to see if they are anagrams
     * (by sorting both and comparing). Group them together.
     * Inefficient due to repeated pairwise comparison.
     */
    public List<List<String>> groupAnagrams(String[] strs) {
        boolean[] grouped = new boolean[strs.length];
        List<List<String>> result = new ArrayList<>();

        for (int i = 0; i < strs.length; i++) {
            if (grouped[i]) continue;

            List<String> group = new ArrayList<>();
            group.add(strs[i]);
            grouped[i] = true;

            char[] sortedI = strs[i].toCharArray();
            Arrays.sort(sortedI);

            for (int j = i + 1; j < strs.length; j++) {
                if (grouped[j]) continue;

                char[] sortedJ = strs[j].toCharArray();
                Arrays.sort(sortedJ);

                if (Arrays.equals(sortedI, sortedJ)) {
                    group.add(strs[j]);
                    grouped[j] = true;
                }
            }

            result.add(group);
        }

        return result;
    }

    public static void main(String[] args) {
        GroupAnagramsBrute sol = new GroupAnagramsBrute();

        String[] strs = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(sol.groupAnagrams(strs));
        // Expected: [["eat","tea","ate"],["tan","nat"],["bat"]]
    }
}
