// Time Complexity:  O(n) - single pass with O(1) map lookups
// Space Complexity: O(n) - HashMap stores up to n elements

import java.util.HashMap;
import java.util.Map;

public class TwoSumOptimal {

    /**
     * Optimal: One-pass HashMap.
     * For each number, calculate its complement (target - num).
     * If the complement is already in the map, we found our pair.
     * Otherwise, store the current number → index mapping.
     */
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>(); // value → index

        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];

            if (map.containsKey(complement)) {
                return new int[]{map.get(complement), i}; // complement found earlier
            }

            map.put(nums[i], i); // store current value with its index
        }

        return new int[]{}; // should never reach here per problem guarantee
    }

    public static void main(String[] args) {
        TwoSumOptimal sol = new TwoSumOptimal();

        int[] nums1 = {2, 7, 11, 15};
        int[] result1 = sol.twoSum(nums1, 9);
        System.out.println(result1[0] + ", " + result1[1]); // Expected: 0, 1

        int[] nums2 = {3, 2, 4};
        int[] result2 = sol.twoSum(nums2, 6);
        System.out.println(result2[0] + ", " + result2[1]); // Expected: 1, 2
    }
}
