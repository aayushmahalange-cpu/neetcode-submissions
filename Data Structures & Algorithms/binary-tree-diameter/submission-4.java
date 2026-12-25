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
    public class Info{
        int h;
        int d;

        public Info(int h,int d){
            this.h=h;
            this.d=d;
        }
    }
    public Info diameter(TreeNode root){
        if(root==null)return new Info(0,0);
        Info left=diameter(root.left);
        Info right=diameter(root.right);

        
        int dia=left.h+right.h;
        int fd=Math.max(left.d,Math.max(right.d,dia));
        int fh=Math.max(left.h,right.h)+1;
        return new Info(fh,fd);
    }
    public int diameterOfBinaryTree(TreeNode root) {
        return diameter(root).d;
    }
}
