// Time Complexity:  O(n) - single pass through the array
// Space Complexity: O(1) - only a few variables used

public class FindClosestNumberToZeroBrute {

    /**
     * Brute Force: Linear scan tracking the minimum absolute value seen so far.
     * If two numbers are equally close to zero, return the positive one.
     */
    public int findClosestNumber(int[] nums) {
        int closest = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Check if current number is strictly closer to zero
            if (Math.abs(nums[i]) < Math.abs(closest)) {
                closest = nums[i];
            }
            // Tie-breaking: if equal distance, prefer the positive number
            else if (Math.abs(nums[i]) == Math.abs(closest) && nums[i] > closest) {
                closest = nums[i];
            }
        }

        return closest;
    }

    public static void main(String[] args) {
        FindClosestNumberToZeroBrute sol = new FindClosestNumberToZeroBrute();

        int[] nums1 = {-4, -2, 1, 4, 8};
        System.out.println(sol.findClosestNumber(nums1)); // Expected: 1

        int[] nums2 = {2, -1, 1};
        System.out.println(sol.findClosestNumber(nums2)); // Expected: 1 (tie → positive wins)
    }
}
