// Time Complexity:  O(k) - stop as soon as k-th element is found
// Space Complexity: O(h) - stack stores at most h nodes (h = tree height)

import java.util.Stack;

public class KthSmallestElementInABSTOptimal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Optimal: Iterative inorder using a Stack — stop exactly at the k-th node.
     * Avoids visiting all n nodes; exits early once the k-th smallest is reached.
     * Key insight: inorder traversal of a BST yields values in sorted ascending order.
     */
    public int kthSmallest(TreeNode root, int k) {
        Stack<TreeNode> stack = new Stack<>();
        TreeNode curr = root;

        while (curr != null || !stack.isEmpty()) {
            // Push all left children onto the stack
            while (curr != null) {
                stack.push(curr);
                curr = curr.left;
            }

            curr = stack.pop(); // process the leftmost unvisited node
            k--;                // we've found the k-th smallest so far

            if (k == 0) return curr.val; // early exit!

            curr = curr.right; // move to right subtree
        }

        return -1; // should never reach here if k is valid
    }

    public static void main(String[] args) {
        KthSmallestElementInABSTOptimal sol = new KthSmallestElementInABSTOptimal();

        TreeNode root1 = new TreeNode(3,
            new TreeNode(1, null, new TreeNode(2)),
            new TreeNode(4));
        System.out.println(sol.kthSmallest(root1, 1)); // Expected: 1

        TreeNode root2 = new TreeNode(5,
            new TreeNode(3, new TreeNode(2, new TreeNode(1), null), new TreeNode(4)),
            new TreeNode(6));
        System.out.println(sol.kthSmallest(root2, 3)); // Expected: 3
    }
}
