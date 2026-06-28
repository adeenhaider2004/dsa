// Time Complexity:  O(n) - single pass through the list
// Space Complexity: O(1) - in-place pointer manipulation, no extra storage

public class RemoveDuplicatesFromSortedListOptimal {

    static class ListNode {
        int val; ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /**
     * Optimal: Single pointer, in-place.
     * Since the list is sorted, duplicates are always adjacent.
     * When the next node has the same value, skip it by updating curr.next.
     * Otherwise, advance the pointer.
     */
    public ListNode deleteDuplicates(ListNode head) {
        ListNode curr = head;

        while (curr != null && curr.next != null) {
            if (curr.val == curr.next.val) {
                curr.next = curr.next.next; // skip the duplicate node
            } else {
                curr = curr.next; // move to next distinct node
            }
        }

        return head;
    }

    private void print(ListNode head) {
        while (head != null) {
            System.out.print(head.val + (head.next != null ? " -> " : ""));
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        RemoveDuplicatesFromSortedListOptimal sol = new RemoveDuplicatesFromSortedListOptimal();

        ListNode list1 = new ListNode(1, new ListNode(1, new ListNode(2)));
        sol.print(sol.deleteDuplicates(list1)); // Expected: 1 -> 2

        ListNode list2 = new ListNode(1, new ListNode(1,
            new ListNode(2, new ListNode(3, new ListNode(3)))));
        sol.print(sol.deleteDuplicates(list2)); // Expected: 1 -> 2 -> 3
    }
}
