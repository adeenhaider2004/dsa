// Time Complexity:  O(n^2) - for each element we check subsequent elements
// Space Complexity: O(n) - storing the result list

import java.util.ArrayList;
import java.util.List;

public class SummaryRangesBrute {

    /**
     * Brute Force: For each element, check how far the consecutive sequence extends
     * using a nested comparison. Inefficient but easy to reason about.
     */
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int n = nums.length;
        boolean[] visited = new boolean[n];

        for (int i = 0; i < n; i++) {
            if (visited[i]) continue;

            int j = i;
            // Extend the range while elements are consecutive
            while (j + 1 < n && nums[j + 1] == nums[j] + 1) {
                visited[j] = true;
                j++;
            }
            visited[j] = true;

            // Format the range
            if (j == i) {
                result.add(String.valueOf(nums[i]));
            } else {
                result.add(nums[i] + "->" + nums[j]);
            }
        }

        return result;
    }

    public static void main(String[] args) {
        SummaryRangesBrute sol = new SummaryRangesBrute();

        int[] nums1 = {0, 1, 2, 4, 5, 7};
        System.out.println(sol.summaryRanges(nums1)); // Expected: ["0->2","4->5","7"]

        int[] nums2 = {0, 2, 3, 4, 6, 8, 9};
        System.out.println(sol.summaryRanges(nums2)); // Expected: ["0","2->4","6","8->9"]
    }
}
