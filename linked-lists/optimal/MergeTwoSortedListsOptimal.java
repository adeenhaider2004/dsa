// Time Complexity:  O(n + m) - single pass comparing and linking nodes
// Space Complexity: O(1) - only a dummy head; nodes reused from input lists

public class MergeTwoSortedListsOptimal {

    static class ListNode {
        int val; ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /**
     * Optimal: Two-pointer merge in O(n + m) with O(1) extra space.
     * Use a dummy head to simplify edge cases.
     * At each step, attach the smaller of the two current heads to the merged list.
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0); // sentinel node
        ListNode curr  = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                curr.next = list1; // pick the smaller node from list1
                list1 = list1.next;
            } else {
                curr.next = list2; // pick the smaller node from list2
                list2 = list2.next;
            }
            curr = curr.next; // advance the merged list pointer
        }

        // Attach the remaining nodes (at most one list is non-null)
        curr.next = (list1 != null) ? list1 : list2;

        return dummy.next;
    }

    private void print(ListNode head) {
        while (head != null) {
            System.out.print(head.val + (head.next != null ? " -> " : ""));
            head = head.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        MergeTwoSortedListsOptimal sol = new MergeTwoSortedListsOptimal();

        ListNode l1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode l2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        sol.print(sol.mergeTwoLists(l1, l2)); // Expected: 1 -> 1 -> 2 -> 3 -> 4 -> 4

        // Empty list edge case
        sol.print(sol.mergeTwoLists(null, null)); // Expected: (empty)
    }
}
