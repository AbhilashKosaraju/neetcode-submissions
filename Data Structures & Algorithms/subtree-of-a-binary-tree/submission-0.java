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
    
    public boolean dfs(TreeNode left, TreeNode right) {
            if(left == null && right == null)
                return true;
            if(left == null || right == null)
                return false;
            return ((right.val == left.val) && dfs(left.left, right.left) && dfs(left.right, right.right));
        }
    public boolean traverse(TreeNode root, TreeNode subRoot) {
         if (root == null)
            return false;
            return dfs(root,subRoot) || traverse(root.left, subRoot) || traverse(root.right, subRoot);
        }

    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        // sanity checks
        if(root == null)
            return false;
        return traverse(root, subRoot);
    }
}
