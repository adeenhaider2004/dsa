// Time Complexity:  O(n) - full inorder traversal to collect all values
// Space Complexity: O(n) - list stores all node values

import java.util.ArrayList;
import java.util.List;

public class KthSmallestElementInABSTBrute {

    static class TreeNode {
        int val; TreeNode left, right;
        TreeNode(int val) { this.val = val; }
        TreeNode(int val, TreeNode l, TreeNode r) { this.val = val; left = l; right = r; }
    }

    /**
     * Brute Force: Perform a full inorder traversal (left → root → right) to collect
     * all values in sorted order, then return the element at index k-1.
     */
    public int kthSmallest(TreeNode root, int k) {
        List<Integer> values = new ArrayList<>();
        inorder(root, values);
        return values.get(k - 1); // k is 1-indexed
    }

    private void inorder(TreeNode node, List<Integer> values) {
        if (node == null) return;
        inorder(node.left, values);   // visit left subtree first (smaller values)
        values.add(node.val);          // visit current node
        inorder(node.right, values);  // visit right subtree (larger values)
    }

    public static void main(String[] args) {
        KthSmallestElementInABSTBrute sol = new KthSmallestElementInABSTBrute();

        //     3
        //    1 4
        //     2
        TreeNode root1 = new TreeNode(3,
            new TreeNode(1, null, new TreeNode(2)),
            new TreeNode(4));
        System.out.println(sol.kthSmallest(root1, 1)); // Expected: 1

        //       5
        //      3 6
        //     2 4
        //    1
        TreeNode root2 = new TreeNode(5,
            new TreeNode(3,
                new TreeNode(2, new TreeNode(1), null),
                new TreeNode(4)),
            new TreeNode(6));
        System.out.println(sol.kthSmallest(root2, 3)); // Expected: 3
    }
}
