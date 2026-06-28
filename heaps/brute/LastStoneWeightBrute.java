// Time Complexity:  O(n^2 log n) - sort on every iteration (up to n iterations)
// Space Complexity: O(1) - sorting in-place (using ArrayList for convenience)

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LastStoneWeightBrute {

    /**
     * Brute Force: Sort the list on every iteration to find the two heaviest stones.
     * Smash them, put back the remainder (if any), and repeat until one or zero stones remain.
     */
    public int lastStoneWeight(int[] stones) {
        List<Integer> list = new ArrayList<>();
        for (int s : stones) list.add(s);

        while (list.size() > 1) {
            Collections.sort(list); // O(n log n) each round

            int n    = list.size();
            int y    = list.remove(n - 1); // heaviest
            int x    = list.remove(n - 2); // second heaviest

            if (x != y) {
                list.add(y - x); // remainder stone after smashing
            }
            // if x == y, both are destroyed — don't add anything
        }

        return list.isEmpty() ? 0 : list.get(0);
    }

    public static void main(String[] args) {
        LastStoneWeightBrute sol = new LastStoneWeightBrute();

        System.out.println(sol.lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1})); // Expected: 1
        System.out.println(sol.lastStoneWeight(new int[]{1}));                 // Expected: 1
    }
}
