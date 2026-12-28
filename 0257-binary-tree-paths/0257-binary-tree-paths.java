/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */

class Solution {

    public List<String> binaryTreePaths(TreeNode root) {

        List<String> ans = new ArrayList<>();

        // Empty tree
        if (root == null) {
            return ans;
        }

        // Call helper function
        helper(root, "", ans);

        return ans;
    }

    public void helper(TreeNode root, String path, List<String> ans) {

        // Base condition
        if (root == null) {
            return;
        }

        // Add current node value
        path = path + root.val;

        // Check if current node is a leaf
        if (root.left == null && root.right == null) {
            ans.add(path);
            return;
        }

        // Add arrow
        path = path + "->";

        // Traverse left subtree
        helper(root.left, path, ans);

        // Traverse right subtree
        helper(root.right, path, ans);
    }
}
