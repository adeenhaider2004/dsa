// Time Complexity:  O(n) - single pass with a start pointer
// Space Complexity: O(n) - result list only

import java.util.ArrayList;
import java.util.List;

public class SummaryRangesOptimal {

    /**
     * Optimal: Single-pass with a 'start' pointer.
     * When the next element is NOT consecutive (or we hit the end),
     * we close the current range and open a new one.
     */
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int i = 0;
        int n = nums.length;

        while (i < n) {
            int start = i;

            // Advance while next element is consecutive
            while (i + 1 < n && nums[i + 1] == nums[i] + 1) {
                i++;
            }

            // Build range string
            if (start == i) {
                result.add(String.valueOf(nums[start]));
            } else {
                result.add(nums[start] + "->" + nums[i]);
            }

            i++; // move to the next potential range start
        }

        return result;
    }

    public static void main(String[] args) {
        SummaryRangesOptimal sol = new SummaryRangesOptimal();

        int[] nums1 = {0, 1, 2, 4, 5, 7};
        System.out.println(sol.summaryRanges(nums1)); // Expected: ["0->2","4->5","7"]

        int[] nums2 = {0, 2, 3, 4, 6, 8, 9};
        System.out.println(sol.summaryRanges(nums2)); // Expected: ["0","2->4","6","8->9"]
    }
}
