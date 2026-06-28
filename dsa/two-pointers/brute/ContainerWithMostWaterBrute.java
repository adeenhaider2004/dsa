// Time Complexity:  O(n^2) - every pair of lines is evaluated
// Space Complexity: O(1) - only tracking the max area

public class ContainerWithMostWaterBrute {

    /**
     * Brute Force: Check every pair of vertical lines (i, j).
     * Water area = distance × min height. Track the maximum.
     */
    public int maxArea(int[] height) {
        int maxWater = 0;

        for (int i = 0; i < height.length - 1; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int width    = j - i;                       // horizontal distance
                int minHt    = Math.min(height[i], height[j]); // water level = shorter wall
                int area     = width * minHt;
                maxWater     = Math.max(maxWater, area);
            }
        }

        return maxWater;
    }

    public static void main(String[] args) {
        ContainerWithMostWaterBrute sol = new ContainerWithMostWaterBrute();

        int[] height1 = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println(sol.maxArea(height1)); // Expected: 49

        int[] height2 = {1, 1};
        System.out.println(sol.maxArea(height2)); // Expected: 1
    }
}
