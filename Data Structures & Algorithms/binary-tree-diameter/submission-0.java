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
    int diameter;
    public int diameterOfBinaryTree(TreeNode root) {
        diameter = 0;
        longestPath(root);
        return diameter;
    } 
    
    public int longestPath(TreeNode root) {
        if(root == null)
            return 0;
        int left = longestPath(root.left);
        int right = longestPath(root.right);
        
        diameter = Math.max(diameter, right+left);
        
        return Math.max(right, left) +1;
    }
}
