// Time Complexity:  O(n) - single DFS pass; each node visited exactly once
// Space Complexity: O(h) - recursion stack depth

public class DiameterOfBinaryTreeOptimal {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    private int maxDiameter = 0; // global maximum diameter found so far

    /**
     * Optimal: Single DFS pass — compute height and update diameter simultaneously.
     * At each node, the local diameter = leftHeight + rightHeight.
     * Update the global maximum during the same recursive call that computes height.
     */
    public int diameterOfBinaryTree(TreeNode root) {
        dfs(root);
        return maxDiameter;
    }

    private int dfs(TreeNode node) {
        if (node == null) return 0;

        int leftH  = dfs(node.left);   // height of left subtree
        int rightH = dfs(node.right);  // height of right subtree

        // Update global diameter: path through this node = leftH + rightH edges
        maxDiameter = Math.max(maxDiameter, leftH + rightH);

        return 1 + Math.max(leftH, rightH); // return height of this subtree
    }

    public static void main(String[] args) {
        DiameterOfBinaryTreeOptimal sol = new DiameterOfBinaryTreeOptimal();

        TreeNode root1 = new TreeNode(1,
            new TreeNode(2, new TreeNode(4), new TreeNode(5)),
            new TreeNode(3));
        System.out.println(sol.diameterOfBinaryTree(root1)); // Expected: 3

        DiameterOfBinaryTreeOptimal sol2 = new DiameterOfBinaryTreeOptimal();
        TreeNode root2 = new TreeNode(1, new TreeNode(2), null);
        System.out.println(sol2.diameterOfBinaryTree(root2)); // Expected: 1
    }
}
