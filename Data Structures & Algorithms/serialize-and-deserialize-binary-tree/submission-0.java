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

public class Codec {
    int i;
    public void preOrder(TreeNode root, StringBuilder sb){
        if(root == null){
            sb.append("N ");
            return;
        }
        sb.append(root.val).append(' ');
        preOrder(root.left, sb);
        preOrder(root.right, sb);
    }

    // Encodes a tree to a single string.
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        preOrder(root, sb);
        sb.deleteCharAt(sb.length() - 1); // remove trailing space
        return sb.toString();
    }

    public TreeNode reOrder(String[] s){
        if(s[i].equals("N")){
            i++;
            return null;
        }

        TreeNode node = new TreeNode(Integer.parseInt(s[i++]));
        node.left = reOrder(s);
        node.right = reOrder(s);

        return node;
    }

    // Decodes your encoded data to tree.
    public TreeNode deserialize(String data) {
        String[] s = data.split("\\s+"); 

        i = 0;
        TreeNode root = reOrder(s);

        return root;
    }
}
