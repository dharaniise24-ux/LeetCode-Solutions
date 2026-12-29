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
    public int pseudoPalindromicPaths(TreeNode root) { return count(root, 0); }
    int count(TreeNode n, int bits) {
        if (n == null) return 0;
        bits ^= 1 << n.val;
        return (n.left == n.right) ? ((bits & (bits - 1)) == 0 ? 1 : 0) : count(n.left, bits) + count(n.right, bits);
    }
}
