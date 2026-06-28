// Time Complexity:  O(n) - traverse list once to collect values, once to rebuild
// Space Complexity: O(n) - storing unique values in a list

import java.util.ArrayList;
import java.util.List;

public class RemoveDuplicatesFromSortedListBrute {

    static class ListNode {
        int val; ListNode next;
        ListNode(int val) { this.val = val; }
        ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    /**
     * Brute Force: Traverse the list, collect unique values into an ArrayList,
     * then rebuild the linked list from scratch.
     */
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;

        List<Integer> unique = new ArrayList<>();
        ListNode curr = head;

        // Collect unique values (list is sorted so duplicates are adjacent)
        while (curr != null) {
            if (unique.isEmpty() || unique.get(unique.size() - 1) != curr.val) {
                unique.add(curr.val);
            }
            curr = curr.next;
        }

        // Rebuild the linked list from the unique values
        ListNode dummy = new ListNode(0);
        ListNode builder = dummy;
        for (int val : unique) {
            builder.next = new ListNode(val);
            builder = builder.next;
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
        RemoveDuplicatesFromSortedListBrute sol = new RemoveDuplicatesFromSortedListBrute();

        ListNode list1 = new ListNode(1, new ListNode(1, new ListNode(2)));
        sol.print(sol.deleteDuplicates(list1)); // Expected: 1 -> 2

        ListNode list2 = new ListNode(1, new ListNode(1,
            new ListNode(2, new ListNode(3, new ListNode(3)))));
        sol.print(sol.deleteDuplicates(list2)); // Expected: 1 -> 2 -> 3
    }
}
