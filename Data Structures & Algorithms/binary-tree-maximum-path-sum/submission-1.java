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
    int max;
    public int postOrder(TreeNode root){
        if(root == null){
            return 0;
        }
       
        // Ignore negative child paths by clamping them to 0
        int left = Math.max(0, postOrder(root.left));
        int right = Math.max(0, postOrder(root.right));

        // Update global max using root as the highest (turning) node of a path
        max = Math.max(max, root.val + left +right);

        // Return the best single branch that root's parent can extend
        return root.val + Math.max(right, left);
    }
    public int maxPathSum(TreeNode root) {
        max  = Integer.MIN_VALUE;
        int sum = postOrder(root);
        max = Math.max(sum, max);
        return max;
    }
}
