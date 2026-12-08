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
    public int countNodes(TreeNode root) {
        if(root==null){
            return 0;
        }
        int left=leftHeight(root.left);
        int right=rightHeight(root.right);
        if(left==right){
            return (1 << (left + 1)) - 1;

        }
        else{
            return 1+countNodes(root.left)+countNodes(root.right);

        }
        
    }
    public int leftHeight(TreeNode root){
        if(root==null){
            return 0;
        }
        int count=0;
        while(root!=null){
            count++;
            root=root.left;
        }
        return count;
    }
    public int rightHeight(TreeNode root){
        if(root==null){
            return 0;
        }
        int count=0;
        while(root!=null){
            count++;
            root=root.right;
        }
        return count;
    }
}