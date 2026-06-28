// Time Complexity:  O(n) - visit each node once
// Space Complexity: O(n) - HashSet stores visited nodes

import java.util.HashSet;
import java.util.Set;

public class LinkedListCycleBrute {

    static class ListNode {
        int val; ListNode next;
        ListNode(int val) { this.val = val; }
    }

    /**
     * Brute Force: Store every visited node in a HashSet.
     * If we encounter a node we've already seen, there's a cycle.
     * Uses O(n) extra space for the set.
     */
    public boolean hasCycle(ListNode head) {
        Set<ListNode> visited = new HashSet<>();

        ListNode curr = head;
        while (curr != null) {
            if (visited.contains(curr)) {
                return true; // revisiting a node means there's a cycle
            }
            visited.add(curr);
            curr = curr.next;
        }

        return false; // reached null → no cycle
    }

    public static void main(String[] args) {
        LinkedListCycleBrute sol = new LinkedListCycleBrute();

        // Build a list with a cycle: 3 → 2 → 0 → -4 → (back to 2)
        ListNode head = new ListNode(3);
        ListNode node2 = new ListNode(2);
        ListNode node0 = new ListNode(0);
        ListNode nodeMinus4 = new ListNode(-4);
        head.next = node2;
        node2.next = node0;
        node0.next = nodeMinus4;
        nodeMinus4.next = node2; // cycle here

        System.out.println(sol.hasCycle(head)); // Expected: true

        // No cycle: 1 → 2
        ListNode noCycle = new ListNode(1);
        noCycle.next = new ListNode(2);
        System.out.println(sol.hasCycle(noCycle)); // Expected: false
    }
}
