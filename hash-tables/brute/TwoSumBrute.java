// Time Complexity:  O(n^2) - every pair is checked
// Space Complexity: O(1) - no extra data structure

public class TwoSumBrute {

    /**
     * Brute Force: Check every possible pair (i, j) where i < j.
     * Return the indices when their values sum to the target.
     */
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i, j}; // found the pair
                }
            }
        }

        return new int[]{}; // guaranteed to have a solution per problem constraints
    }

    public static void main(String[] args) {
        TwoSumBrute sol = new TwoSumBrute();

        int[] nums1 = {2, 7, 11, 15};
        int[] result1 = sol.twoSum(nums1, 9);
        System.out.println(result1[0] + ", " + result1[1]); // Expected: 0, 1

        int[] nums2 = {3, 2, 4};
        int[] result2 = sol.twoSum(nums2, 6);
        System.out.println(result2[0] + ", " + result2[1]); // Expected: 1, 2
    }
}
