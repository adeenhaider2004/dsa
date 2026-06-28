// Time Complexity:  O(n) - every node is visited once
// Space Complexity: O(n) - queue holds up to n/2 nodes at the widest level

import java.util.LinkedList;
import java.util.Queue;

public class InvertBinaryTreeBrute {

    // --- TreeNode definition ---
    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Brute Force: Iterative BFS using a queue.
     * For each node dequeued, swap its left and right children,
     * then enqueue both children (if they exist).
     */
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();

            // Swap left and right children
            TreeNode temp = node.left;
            node.left     = node.right;
            node.right    = temp;

            if (node.left  != null) queue.offer(node.left);
            if (node.right != null) queue.offer(node.right);
        }

        return root;
    }

    // Helper: inorder print for verification
    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.val + " ");
        inorder(node.right);
    }

    public static void main(String[] args) {
        InvertBinaryTreeBrute sol = new InvertBinaryTreeBrute();

        //      4
        //    2   7
        //   1 3 6 9
        TreeNode root = new TreeNode(4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)),
            new TreeNode(7, new TreeNode(6), new TreeNode(9)));

        sol.invertTree(root);
        sol.inorder(root); // Expected inorder of inverted tree: 9 7 6 4 3 2 1
        System.out.println();
    }
}
