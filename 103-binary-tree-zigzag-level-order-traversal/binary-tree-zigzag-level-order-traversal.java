class Solution {
    public List<List<Integer>> zigzagLevelOrder(TreeNode root) {

        List<List<Integer>> ans = new ArrayList<>();

        if (root == null) {
            return ans;
        }

        Deque<TreeNode> que = new LinkedList<>();
        que.addLast(root);

        boolean leftToRight = true;

        while (!que.isEmpty()) {

            int size = que.size();
            List<Integer> li = new ArrayList<>();

            for (int i = 0; i < size; i++) {

                if (leftToRight) {

                    TreeNode node = que.pollFirst();
                    li.add(node.val);

                    if (node.left != null) {
                        que.addLast(node.left);
                    }

                    if (node.right != null) {
                        que.addLast(node.right);
                    }

                } else {

                    TreeNode node = que.pollLast();
                    li.add(node.val);

                    if (node.right != null) {
                        que.addFirst(node.right);
                    }

                    if (node.left != null) {
                        que.addFirst(node.left);
                    }
                }
            }

            ans.add(li);
            leftToRight = !leftToRight;
        }

        return ans;
    }
}
