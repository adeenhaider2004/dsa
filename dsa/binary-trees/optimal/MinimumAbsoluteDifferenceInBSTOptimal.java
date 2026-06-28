// Time Complexity:  O(n) - single inorder traversal with O(1) per-node work
// Space Complexity: O(h) - recursion stack (h = tree height)

public class MinimumAbsoluteDifferenceInBSTOptimal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    private int minDiff = Integer.MAX_VALUE;
    private TreeNode prev = null; // the previously visited node in inorder

    /**
     * Optimal: Inorder traversal with a 'prev' pointer.
     * Since BST inorder is sorted, the minimum difference is always between
     * two consecutive nodes in the traversal — no need to store all values.
     */
    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        return minDiff;
    }

    private void inorder(TreeNode node) {
        if (node == null) return;

        inorder(node.left); // process smaller values first

        if (prev != null) {
            // Current difference is between this node and the previous inorder node
            minDiff = Math.min(minDiff, node.val - prev.val);
        }
        prev = node; // update previous node

        inorder(node.right); // process larger values
    }

    public static void main(String[] args) {
        MinimumAbsoluteDifferenceInBSTOptimal sol = new MinimumAbsoluteDifferenceInBSTOptimal();

        TreeNode root1 = new TreeNode(4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)),
            new TreeNode(6));
        System.out.println(sol.getMinimumDifference(root1)); // Expected: 1
    }
}
