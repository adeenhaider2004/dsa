// Time Complexity:  O(n) - every node visited once
// Space Complexity: O(h) - call stack depth equals tree height h (O(log n) balanced, O(n) skewed)

public class InvertBinaryTreeOptimal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Optimal: Recursive DFS — elegant post-order inversion.
     * Recursively invert left and right subtrees, then swap them at the current node.
     * Clean and minimal — the most natural representation of the problem.
     */
    public TreeNode invertTree(TreeNode root) {
        if (root == null) return null; // base case

        // Recursively invert both subtrees
        TreeNode left  = invertTree(root.left);
        TreeNode right = invertTree(root.right);

        // Swap children
        root.left  = right;
        root.right = left;

        return root;
    }

    private void inorder(TreeNode node) {
        if (node == null) return;
        inorder(node.left);
        System.out.print(node.val + " ");
        inorder(node.right);
    }

    public static void main(String[] args) {
        InvertBinaryTreeOptimal sol = new InvertBinaryTreeOptimal();

        TreeNode root = new TreeNode(4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)),
            new TreeNode(7, new TreeNode(6), new TreeNode(9)));

        sol.invertTree(root);
        sol.inorder(root); // Expected: 9 7 6 4 3 2 1
        System.out.println();
    }
}
