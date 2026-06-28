// Time Complexity:  O(n log n) - each insert/poll on the heap is O(log n)
// Space Complexity: O(n) - heap stores all stones

import java.util.Collections;
import java.util.PriorityQueue;

public class LastStoneWeightOptimal {

    /**
     * Optimal: Max-Heap (simulate with negated values in Java's min-heap).
     * Always poll the two largest stones in O(log n), smash them, and push
     * the remainder back. Far more efficient than re-sorting every round.
     */
    public int lastStoneWeight(int[] stones) {
        // Java's PriorityQueue is a min-heap; negate values to simulate max-heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());

        for (int s : stones) maxHeap.offer(s);

        while (maxHeap.size() > 1) {
            int y = maxHeap.poll(); // largest stone
            int x = maxHeap.poll(); // second largest

            if (x != y) {
                maxHeap.offer(y - x); // push remainder
            }
        }

        return maxHeap.isEmpty() ? 0 : maxHeap.peek();
    }

    public static void main(String[] args) {
        LastStoneWeightOptimal sol = new LastStoneWeightOptimal();

        System.out.println(sol.lastStoneWeight(new int[]{2, 7, 4, 1, 8, 1})); // Expected: 1
        System.out.println(sol.lastStoneWeight(new int[]{1}));                 // Expected: 1
    }
}
