// Time Complexity:  O(n) - one pass to build frequency map, then O(1) lookup
// Space Complexity: O(1) - map has at most 26 entries (alphabet)

import java.util.HashMap;
import java.util.Map;

public class MaximumNumberOfBalloonsOptimal {

    /**
     * Optimal: Use a HashMap to count character frequencies in one pass.
     * Then use getOrDefault for clean, general lookup.
     * Scales well if the target word changes — just change the divisors map.
     */
    public int maxNumberOfBalloons(String text) {
        Map<Character, Integer> freq = new HashMap<>();

        // Build frequency map for all characters in text
        for (char c : text.toCharArray()) {
            freq.put(c, freq.getOrDefault(c, 0) + 1);
        }

        // "balloon" requires: b/1, a/1, l/2, o/2, n/1
        int instances = Integer.MAX_VALUE;
        instances = Math.min(instances, freq.getOrDefault('b', 0));
        instances = Math.min(instances, freq.getOrDefault('a', 0));
        instances = Math.min(instances, freq.getOrDefault('l', 0) / 2); // l appears twice
        instances = Math.min(instances, freq.getOrDefault('o', 0) / 2); // o appears twice
        instances = Math.min(instances, freq.getOrDefault('n', 0));

        return instances;
    }

    public static void main(String[] args) {
        MaximumNumberOfBalloonsOptimal sol = new MaximumNumberOfBalloonsOptimal();

        System.out.println(sol.maxNumberOfBalloons("nlaebolko"));        // Expected: 1
        System.out.println(sol.maxNumberOfBalloons("loonbalxballpoon")); // Expected: 2
        System.out.println(sol.maxNumberOfBalloons("leetcode"));         // Expected: 0
    }
}
