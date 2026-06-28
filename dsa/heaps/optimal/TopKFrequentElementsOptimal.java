// Time Complexity:  O(n log k) - heap operations capped at size k
// Space Complexity: O(n) - frequency map + heap of size k

import java.util.*;

public class TopKFrequentElementsOptimal {

    /**
     * Optimal: Min-Heap of size k keyed by frequency.
     * Same idea as Kth Largest — keep only the k most frequent elements in the heap.
     * The heap root is always the least frequent of the top-k, and gets evicted when
     * a more frequent element arrives. Final heap contents = answer.
     */
    public int[] topKFrequent(int[] nums, int k) {
        // Step 1: Build frequency map
        Map<Integer, Integer> freq = new HashMap<>();
        for (int num : nums) {
            freq.put(num, freq.getOrDefault(num, 0) + 1);
        }

        // Step 2: Min-heap ordered by frequency (least frequent at root)
        PriorityQueue<Integer> minHeap = new PriorityQueue<>(
            (a, b) -> freq.get(a) - freq.get(b)
        );

        for (int key : freq.keySet()) {
            minHeap.offer(key);
            if (minHeap.size() > k) {
                minHeap.poll(); // evict the least frequent element
            }
        }

        // Step 3: Drain heap into result array
        int[] result = new int[k];
        for (int i = 0; i < k; i++) {
            result[i] = minHeap.poll();
        }

        return result;
    }

    public static void main(String[] args) {
        TopKFrequentElementsOptimal sol = new TopKFrequentElementsOptimal();

        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1, 1, 1, 2, 2, 3}, 2)));
        // Expected: [1, 2] (order may vary)

        System.out.println(Arrays.toString(sol.topKFrequent(new int[]{1}, 1)));
        // Expected: [1]
    }
}
