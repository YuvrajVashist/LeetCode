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

class Pair {
    TreeNode node;
    int num;

    Pair(TreeNode node, int num) {
        this.node = node;
        this.num = num;
    }
}

class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        int width = 0;
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }

        Queue<Pair> q = new LinkedList<>();
        q.offer(new Pair(root, 0));
        while (!q.isEmpty()) {
            int size = q.size();
            int first = 0, last = 0;
            for (int i = 0; i < size; i++) {
                int idx = q.peek().num;
                TreeNode node = q.peek().node;
                q.poll();
                if (i == 0) {
                    first = idx;
                }
                if (i == size - 1) {
                    last = idx;
                }
                if (node.left != null) {
                    q.offer(new Pair(node.left, (2 * idx) + 1 - 1));
                }
                if (node.right != null) {
                    q.offer(new Pair((node.right), (2 * idx) + 2 - 1));
                }
            }

            width = Math.max(width, last - first + 1);
        }
        return width;
    }
}