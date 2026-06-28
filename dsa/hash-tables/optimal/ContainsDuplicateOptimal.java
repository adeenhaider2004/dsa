// Time Complexity:  O(n) - single pass with O(1) HashSet operations
// Space Complexity: O(n) - HashSet stores up to n elements

import java.util.HashSet;
import java.util.Set;

public class ContainsDuplicateOptimal {

    /**
     * Optimal: Use a HashSet for O(1) membership checks.
     * As we iterate, if we see an element already in the set, it's a duplicate.
     * Short-circuit immediately without scanning the rest of the array.
     */
    public boolean containsDuplicate(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for (int num : nums) {
            if (seen.contains(num)) {
                return true; // already seen this number — duplicate!
            }
            seen.add(num); // mark as seen
        }

        return false;
    }

    public static void main(String[] args) {
        ContainsDuplicateOptimal sol = new ContainsDuplicateOptimal();

        int[] nums1 = {1, 2, 3, 1};
        System.out.println(sol.containsDuplicate(nums1)); // Expected: true

        int[] nums2 = {1, 2, 3, 4};
        System.out.println(sol.containsDuplicate(nums2)); // Expected: false
    }
}
