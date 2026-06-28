// Time Complexity:  O(n log n) - building frequency map O(n), then sorting all entries O(n log n)
// Space Complexity: O(n) - frequency map + result array

import java.util.*;

public class TopKFrequentElementsBrute {

    /**
     * Brute Force: Count frequencies with a HashMap, then sort all entries by frequency
     * in descending order, and pick the top k.
     */
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: Build frequency map
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Step 2: Sort all unique numbers by their frequency (descending)
        List<Integer> keys = new ArrayList<>(freq.keySet());
        keys.sort((a, b) -> freq.get(b) - freq.get(a));

        // Step 3: Return the top k elements
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = keys.get(i);
        }

        return result;
    }

    public static void main(String[] args) {
        TopKFrequentElementsBrute sol = new TopKFrequentElementsBrute();

        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
        // Expected: [1, 2]

        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1}, 1)));
        // Expected: [1]
    }
}
