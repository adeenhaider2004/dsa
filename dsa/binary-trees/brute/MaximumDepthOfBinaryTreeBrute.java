// Time Complexity:  O(n) - all nodes visited
// Space Complexity: O(n) - queue can hold up to n/2 nodes at the widest level

import java.util.LinkedList;
import java.util.Queue;

public class MaximumDepthOfBinaryTreeBrute {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Brute Force: BFS level-by-level counter.
     * Each time we finish processing a full level, increment depth.
     */
    public int maxDepth(TreeNode root) {
        if (root == null) return 0;

        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);
        int depth = 0;

        while (!queue.isEmpty()) {
            int levelSize = queue.size(); // number of nodes at this level
            depth++;

            for (int i = 0; i < levelSize; i++) {
                TreeNode node = queue.poll();
                if (node.left  != null) queue.offer(node.left);
                if (node.right != null) queue.offer(node.right);
            }
        }

        return depth;
    }

    public static void main(String[] args) {
        MaximumDepthOfBinaryTreeBrute sol = new MaximumDepthOfBinaryTreeBrute();

        TreeNode root1 = new TreeNode(3,
            new TreeNode(9),
            new TreeNode(20, new TreeNode(15), new TreeNode(7)));
        System.out.println(sol.maxDepth(root1)); // Expected: 3

        TreeNode root2 = new TreeNode(1, null, new TreeNode(2));
        System.out.println(sol.maxDepth(root2)); // Expected: 2
    }
}
