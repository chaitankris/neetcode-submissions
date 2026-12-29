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
    private int preIdx = 0;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        HashMap<Integer, Integer> mp = new HashMap<>();
        int n = inorder.length;
        // HasMap for pos of the element inorder sequence
        for (int i = 0; i < n; i++) {
            mp.put(inorder[i], i);
        }
        return constructTree(preorder, mp, 0, n - 1);
    }

    public TreeNode constructTree(int[] preorder, HashMap<Integer, Integer> mp, int l, int r) {
        // Inclusive inorder slice [l, r] is empty (l == r still has 1 node);
        // return before advancing preIdx so empty children don't consume a root.
        if (l > r) {
            return null;
        }
        int nodeVal = preorder[preIdx++];
        TreeNode node = new TreeNode(nodeVal);
        int idx = mp.get(nodeVal);
        node.left = constructTree(preorder, mp, l, idx - 1);
        node.right = constructTree(preorder, mp, idx + 1, r);
        return node;
    }
}
