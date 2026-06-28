// Time Complexity:  O(n) - visit every node exactly once
// Space Complexity: O(h) - recursion stack depth (h = tree height)

public class MaximumDepthOfBinaryTreeOptimal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Optimal: Recursive DFS.
     * The depth of a node = 1 + max(depth of left subtree, depth of right subtree).
     * Base case: null node has depth 0.
     */
    public int maxDepth(TreeNode root) {
        if (root == null) return 0; // base case: empty subtree

        int leftDepth  = maxDepth(root.left);   // depth of left subtree
        int rightDepth = maxDepth(root.right);  // depth of right subtree

        return 1 + Math.max(leftDepth, rightDepth); // current node adds 1 level
    }

    public static void main(String[] args) {
        MaximumDepthOfBinaryTreeOptimal sol = new MaximumDepthOfBinaryTreeOptimal();

        TreeNode root1 = new TreeNode(3,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(sol.maxDepth(root1)); // Expected: 3

        TreeNode root2 = new TreeNode(1, null, new TreeNode(2));
        System.out.println(sol.maxDepth(root2)); // Expected: 2
    }
}
