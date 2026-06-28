// Time Complexity:  O(n) - each node visited once with bounds propagated
// Space Complexity: O(h) - recursion stack

public class ValidateBinarySearchTreeOptimal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Optimal: DFS with min/max bounds propagated down the tree.
     * When going left,  the current node's value becomes the new upper bound.
     * When going right, the current node's value becomes the new lower bound.
     * This ensures the BST invariant holds globally, not just locally.
     */
    public boolean isValidBST(TreeNode root) {
        return validate(root, Long.MIN_VALUE, Long.MAX_VALUE);
    }

    private boolean validate(TreeNode node, long min, long max) {
        if (node == null) return true; // empty tree is valid

        if (node.val <= min || node.val >= max) {
            return false; // current node violates the bounds
        }

        // Left subtree: values must be < node.val
        // Right subtree: values must be > node.val
        return validate(node.left,  min,       node.val)
            && validate(node.right, node.val,  max);
    }

    public static void main(String[] args) {
        ValidateBinarySearchTreeOptimal sol = new ValidateBinarySearchTreeOptimal();

        TreeNode root1 = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        System.out.println(sol.isValidBST(root1)); // Expected: true

        TreeNode root2 = new TreeNode(5,
            new TreeNode(1),
            new TreeNode(4, new TreeNode(3), new TreeNode(6)));
        System.out.println(sol.isValidBST(root2)); // Expected: false
    }
}
