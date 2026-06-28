// Time Complexity:  O(n log n) - sorting the entire array
// Space Complexity: O(1) - in-place sort (ignoring sort stack)

import java.util.Arrays;

public class KthLargestElementInAnArrayBrute {

    /**
     * Brute Force: Sort the array in descending order and return element at index k-1.
     * Simple and correct, but sorts the entire array even when we only need one element.
     */
    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums); // ascending sort
        return nums[nums.length - k]; // k-th from the end = k-th largest
    }

    public static void main(String[] args) {
        KthLargestElementInAnArrayBrute sol = new KthLargestElementInAnArrayBrute();

        System.out.println(sol.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2)); // Expected: 5
        System.out.println(sol.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4)); // Expected: 4
    }
}
