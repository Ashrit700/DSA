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
    class Pair{
        TreeNode Node;
        long index;

        Pair(TreeNode Node,long index){
            this.Node=Node;
            this.index=index;
        }
    }
    public int widthOfBinaryTree(TreeNode root) {
        if(root==null){
            return 0;
        }
        Queue<Pair>que=new LinkedList<>();
        que.offer(new Pair(root,0));
        int ans=0;
        while(!que.isEmpty()){
            int size=que.size();
            long min=que.peek().index;
            long first=0;
            long last=0;
            for(int i=0;i<size;i++){
                Pair pair=que.poll();
                long currIndex=pair.index-min;
                if(i==0){
                    first=currIndex;
                }
                if(i==size-1){
                    last=currIndex;
                }
                if(pair.Node.left!=null){
                    que.offer(new Pair(pair.Node.left,2*pair.index+1));
                }
                if(pair.Node.right!=null){
                    que.offer(new Pair(pair.Node.right,2*pair.index+2));
                }

            }
            ans=Math.max(ans,(int)(last-first+1));
        }
        return ans;
        
    }
}