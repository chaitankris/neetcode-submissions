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
    public boolean isSameTree(TreeNode p, TreeNode q){
        if( p == null && q == null){
            return true;
        }

        if(p == null || q == null || p.val != q.val ){
            return false;
        }

        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if( root == null && subRoot == null){
            return true;
        }

        if( root == null || subRoot == null){
            return false;
        }
        boolean mid = false;
        if(root != null && subRoot != null && root.val == subRoot.val){
            mid = isSameTree(root, subRoot);
        }

        return mid || isSubtree(root.left, subRoot) || isSubtree(root.right, subRoot);
    }
}
