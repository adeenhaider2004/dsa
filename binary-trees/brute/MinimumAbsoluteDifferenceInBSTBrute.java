// Time Complexity:  O(n^2) - inorder list collected then all pairs compared
// Space Complexity: O(n) - storing all node values

import java.util.ArrayList;
import java.util.List;

public class MinimumAbsoluteDifferenceInBSTBrute {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Brute Force: Collect all values via inorder traversal into a list.
     * Compare every adjacent pair (since inorder of BST is sorted, only adjacent
     * pairs matter — but we check all for brute completeness).
     */
    public int getMinimumDifference(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        inorder(root, values);

        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i < values.size() - 1; i++) {
            // Adjacent pairs in sorted list have smallest possible difference
            minDiff = Math.min(minDiff, values.get(i + 1) - values.get(i));
        }

        return minDiff;
    }

    private void inorder(TreeNode node, List<Integer> values) {
        if (node == null) return;
        inorder(node.left, values);
        values.add(node.val);
        inorder(node.right, values);
    }

    public static void main(String[] args) {
        MinimumAbsoluteDifferenceInBSTBrute sol = new MinimumAbsoluteDifferenceInBSTBrute();

        TreeNode root1 = new TreeNode(4,
            new TreeNode(2, new TreeNode(1), new TreeNode(3)),
            new TreeNode(6));
        System.out.println(sol.getMinimumDifference(root1)); // Expected: 1

        TreeNode root2 = new TreeNode(1,
            new TreeNode(0),
            new TreeNode(48, new TreeNode(12), new TreeNode(49)));
        System.out.println(sol.getMinimumDifference(root2)); // Expected: 1
    }
}
