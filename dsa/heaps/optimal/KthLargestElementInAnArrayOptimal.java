// Time Complexity:  O(n log k) - each of n elements does at most one offer + one poll, each O(log k)
// Space Complexity: O(k) - heap holds exactly k elements

import java.util.PriorityQueue;

public class KthLargestElementInAnArrayOptimal {

    /**
     * Optimal: Min-Heap of size k.
     * Maintain a min-heap containing only the k largest elements seen so far.
     * The root of the heap (the smallest among those k) is the k-th largest overall.
     *
     * Why it works: we keep exactly k elements, all larger than everything we've discarded.
     * The minimum of those k is, by definition, the k-th largest.
     */
    public int findKthLargest(int[] nums, int k) {
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(); // min-heap by default

        for (int num : nums) {
            minHeap.offer(num);          // add current number
            if (minHeap.size() > k) {
                minHeap.poll();          // remove the smallest, keeping top-k
            }
        }

        return minHeap.peek();           // root = k-th largest
    }

    public static void main(String[] args) {
        KthLargestElementInAnArrayOptimal sol = new KthLargestElementInAnArrayOptimal();

        System.out.println(sol.findKthLargest(new int[]{3, 2, 1, 5, 6, 4}, 2));          // Expected: 5
        System.out.println(sol.findKthLargest(new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6}, 4)); // Expected: 4
    }
}
