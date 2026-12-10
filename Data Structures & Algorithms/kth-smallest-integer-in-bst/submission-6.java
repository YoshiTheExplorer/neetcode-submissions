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
    public int kthSmallest(TreeNode root, int k) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode curr = root;
        stack.push(curr);
        while(!stack.isEmpty()){
            while(!stack.isEmpty() && curr != null){
                stack.push(curr);
                curr = curr.left;
            }
            curr = stack.pop();
            if(k <= 1){
                return curr.val;
            }
            k--;
            curr = curr.right;
        }
        return -1;
    }
}
