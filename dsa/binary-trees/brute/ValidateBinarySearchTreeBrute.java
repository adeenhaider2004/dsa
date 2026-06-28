// Time Complexity:  O(n) - full inorder traversal
// Space Complexity: O(n) - list stores all values

import java.util.ArrayList;
import java.util.List;

public class ValidateBinarySearchTreeBrute {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Brute Force: Collect all values via inorder traversal.
     * A valid BST's inorder traversal is strictly increasing.
     * Check that each element is strictly greater than the previous one.
     */
    public boolean isValidBST(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        inorder(root, values);

        for (int i = 1; i < values.size(); i++) {
            if (values.get(i) <= values.get(i - 1)) {
                return false; // not strictly increasing
            }
        }

        return true;
    }

    private void inorder(TreeNode node, List<Integer> values) {
        if (node == null) return;
        inorder(node.left, values);
        values.add(node.val);
        inorder(node.right, values);
    }

    public static void main(String[] args) {
        ValidateBinarySearchTreeBrute sol = new ValidateBinarySearchTreeBrute();

        TreeNode root1 = new TreeNode(2, new TreeNode(1), new TreeNode(3));
        System.out.println(sol.isValidBST(root1)); // Expected: true

        TreeNode root2 = new TreeNode(5,
            new TreeNode(1),
            new TreeNode(4, new TreeNode(3), new TreeNode(6)));
        System.out.println(sol.isValidBST(root2)); // Expected: false
    }
}
