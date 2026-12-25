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
        boolean b;

        public Info(int h,boolean b){
            this.h=h;
            this.b=b;
        }
    }
    public Info isBalanced2(TreeNode root){
          if(root==null) return new Info(0,true);
        Info left=isBalanced2(root.left);
        Info right=isBalanced2(root.right);
        boolean curr=Math.abs(left.h-right.h)<=1;
        boolean newb=left.b && right.b && curr;
        int newh=Math.max(left.h,right.h)+1;
        return new Info(newh,newb);
    }
    public boolean isBalanced(TreeNode root) {
      return isBalanced2(root).b;
    }
}
