// Time Complexity:  O(n) - fast pointer covers at most 2n steps before meeting slow
// Space Complexity: O(1) - only two pointer variables

public class LinkedListCycleOptimal {

    static class ListNode {
        int val; ListNode next;
        ListNode(int val) { this.val = val; }
    }

    /**
     * Optimal: Floyd's Cycle Detection (Tortoise and Hare).
     * 'slow' moves 1 step at a time, 'fast' moves 2 steps.
     * If there's a cycle, fast will eventually catch up to slow inside the cycle.
     * If there's no cycle, fast reaches null first.
     * No extra space needed — O(1).
     */
    public boolean hasCycle(ListNode head) {
        ListNode slow = head; // tortoise: 1 step
        ListNode fast = head; // hare:     2 steps

        while (fast != null && fast.next != null) {
            slow = slow.next;       // advance by 1
            fast = fast.next.next;  // advance by 2

            if (slow == fast) {
                return true; // pointers met → cycle detected
            }
        }

        return false; // fast hit null → no cycle
    }

    public static void main(String[] args) {
        LinkedListCycleOptimal sol = new LinkedListCycleOptimal();

        // List with cycle: 3 → 2 → 0 → -4 → (back to 2)
        ListNode head = new ListNode(3);
        ListNode node2 = new ListNode(2);
        ListNode node0 = new ListNode(0);
        ListNode nodeMinus4 = new ListNode(-4);
        head.next = node2;
        node2.next = node0;
        node0.next = nodeMinus4;
        nodeMinus4.next = node2;

        System.out.println(sol.hasCycle(head)); // Expected: true

        // No cycle
        ListNode noCycle = new ListNode(1);
        noCycle.next = new ListNode(2);
        System.out.println(sol.hasCycle(noCycle)); // Expected: false
    }
}
