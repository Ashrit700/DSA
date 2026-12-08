/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    Map<TreeNode ,TreeNode>parent=new HashMap<>();
    public void markParent(TreeNode root,TreeNode node){
        if(root==null){
            return;
        }
        parent.put(root,node);
        markParent(root.left,root);
        markParent(root.right,root);

    }
    public List<Integer> distanceK(TreeNode root, TreeNode target, int k) {
        List<Integer>arr=new ArrayList<>();
        markParent(root,null);
        List<TreeNode>visited=new ArrayList<>();
        Queue<TreeNode>que=new LinkedList<>();
        que.add(target);
        visited.add(target);
        int d=0;
        while(!que.isEmpty()){
            if(d==k){
                break;
            }
            int size=que.size();
            for(int i=0;i<size;i++){
            TreeNode node=que.poll();
            if(node.left!=null&&!visited.contains(node.left)){
                que.add(node.left);
                visited.add(node.left);
            }
            if(node.right!=null&&!visited.contains(node.right)){
                que.add(node.right);
                visited.add(node.right);
            }
            TreeNode par=parent.get(node);
            if(par!=null&&!visited.contains(par)){
                que.add(par);
                visited.add(par);

            }
            }
            d++;
        }
        while(!que.isEmpty()){
            arr.add(que.poll().val);
        }
        return arr;
        
    }
}