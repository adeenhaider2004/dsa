// Time Complexity:  O(n) - each pointer moves at most n times total
// Space Complexity: O(1) - two pointers only

public class ContainerWithMostWaterOptimal {

    /**
     * Optimal: Two-pointer greedy approach.
     * Start with the widest container (pointers at both ends).
     * Move the pointer pointing to the SHORTER wall inward.
     * Key insight: moving the taller side can only decrease or maintain width,
     * and since height is still capped by the shorter side, it can't improve.
     * Moving the shorter side at least gives a chance at a taller minimum.
     */
    public int maxArea(int[] height) {
        int left     = 0;
        int right    = height.length - 1;
        int maxWater = 0;

        while (left < right) {
            int width = right - left;
            int area  = width * Math.min(height[left], height[right]);
            maxWater  = Math.max(maxWater, area);

            // Move the pointer with the shorter wall
            if (height[left] < height[right]) {
                left++;
            } else {
                right--;
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {
        ContainerWithMostWaterOptimal sol = new ContainerWithMostWaterOptimal();

        int[] height1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(sol.maxArea(height1)); // Expected: 49

        int[] height2 = {1, 1};
        System.out.println(sol.maxArea(height2)); // Expected: 1
    }
}
