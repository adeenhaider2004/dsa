// Time Complexity:  O(n) - single pass, same as brute but with cleaner tie-break logic
// Space Complexity: O(1) - constant extra space

public class FindClosestNumberToZeroOptimal {

    /**
     * Optimal: Same O(n) pass but handles the positive-wins tie-break in one condition.
     * Key insight: after the loop, if closest < 0 and its positive counterpart exists,
     * we already handle it inline using the combined condition below.
     */
    public int findClosestNumber(int[] nums) {
        int closest = nums[0];

        for (int num : nums) {
            // Update closest if this num is strictly nearer OR equally near but positive
            if (Math.abs(num) < Math.abs(closest)
                    || (Math.abs(num) == Math.abs(closest) && num > closest)) {
                closest = num;
            }
        }

        return closest;
    }

    public static void main(String[] args) {
        FindClosestNumberToZeroOptimal sol = new FindClosestNumberToZeroOptimal();

        int[] nums1 = {-4, -2, 1, 4, 8};
        System.out.println(sol.findClosestNumber(nums1)); // Expected: 1

        int[] nums2 = {2, -1, 1};
        System.out.println(sol.findClosestNumber(nums2)); // Expected: 1
    }
}
