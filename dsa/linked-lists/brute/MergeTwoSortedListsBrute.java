// Time Complexity:  O((n + m) log(n + m)) - collecting all values and sorting
// Space Complexity: O(n + m) - storing all values then rebuilding

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MergeTwoSortedListsBrute {

    static class ListNode {
        int val; ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /**
     * Brute Force: Dump all values from both lists into an ArrayList,
     * sort them, then rebuild a new linked list. Simple but wasteful.
     */
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        List<Integer> values = new ArrayList<>();

        // Collect all values
        while (list1 != null) { values.add(list1.val); list1 = list1.next; }
        while (list2 != null) { values.add(list2.val); list2 = list2.next; }

        Collections.sort(values); // sort them all together

        // Rebuild sorted linked list
        ListNode dummy   = new ListNode(0);
        ListNode current = dummy;
        for (int val : values) {
            current.next = new ListNode(val);
            current = current.next;
        }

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
        MergeTwoSortedListsBrute sol = new MergeTwoSortedListsBrute();

        ListNode l1 = new ListNode(1, new ListNode(2, new ListNode(4)));
        ListNode l2 = new ListNode(1, new ListNode(3, new ListNode(4)));
        sol.print(sol.mergeTwoLists(l1, l2)); // Expected: 1 -> 1 -> 2 -> 3 -> 4 -> 4
    }
}
