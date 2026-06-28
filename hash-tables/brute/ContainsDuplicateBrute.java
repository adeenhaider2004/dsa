// Time Complexity:  O(n log n) - sorting the array
// Space Complexity: O(1) - in-place sort (ignoring sort stack)

import java.util.Arrays;

public class ContainsDuplicateBrute {

    /**
     * Brute Force: Sort the array, then compare adjacent elements.
     * If any two adjacent elements are equal, a duplicate exists.
     */
    public boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums); // sort brings duplicates next to each other

        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                return true; // found adjacent duplicate
            }
        }

        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicateBrute sol = new ContainsDuplicateBrute();

        int[] nums1 = {1, 2, 3, 1};
        System.out.println(sol.containsDuplicate(nums1)); // Expected: true

        int[] nums2 = {1, 2, 3, 4};
        System.out.println(sol.containsDuplicate(nums2)); // Expected: false
    }
}
