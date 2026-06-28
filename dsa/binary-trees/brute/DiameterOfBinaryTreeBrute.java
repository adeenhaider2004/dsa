// Time Complexity:  O(n^2) - for each node we compute height of its subtrees independently
// Space Complexity: O(h) - recursion stack

public class DiameterOfBinaryTreeBrute {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Brute Force: For every node, compute left height + right height (edges through that node).
     * Recurse for all nodes and return the maximum. Redundant height computations make this O(n^2).
     */
    public int diameterOfBinaryTree(TreeNode root) {
        if (root == null) return 0;

        // Diameter through the current root
        int leftH  = height(root.left);
        int rightH = height(root.right);
        int throughRoot = leftH + rightH;

        // Diameter might also be entirely within a subtree
        int leftDiam  = diameterOfBinaryTree(root.left);
        int rightDiam = diameterOfBinaryTree(root.right);

        return Math.max(throughRoot, Math.max(leftDiam, rightDiam));
    }

    // Returns the height of the subtree rooted at node
    private int height(TreeNode node) {
        if (node == null) return 0;
        return 1 + Math.max(height(node.left), height(node.right));
    }

    public static void main(String[] args) {
        DiameterOfBinaryTreeBrute sol = new DiameterOfBinaryTreeBrute();

        //     1
        //    2 3
        //   4 5
        TreeNode root1 = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), new TreeNode(5)),
            new TreeNode(3));
        System.out.println(sol.diameterOfBinaryTree(root1)); // Expected: 3

        TreeNode root2 = new TreeNode(1, new TreeNode(2), null);
        System.out.println(sol.diameterOfBinaryTree(root2)); // Expected: 1
    }
}
