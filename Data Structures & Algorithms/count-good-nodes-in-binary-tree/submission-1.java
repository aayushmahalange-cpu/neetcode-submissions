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
    public int goodNodes2(TreeNode root,int max,int count){
        //code 
        if(root==null) return 0;
        if(root.val>=max){
            max=root.val;
            count++;
        }
        if(root.left!=null){
            count=goodNodes2(root.left,max,count);
        }
        if(root.right!=null){
           count= goodNodes2(root.right,max,count);
        }
        return count;
    }
    public int goodNodes(TreeNode root) {
        return goodNodes2(root,Integer.MIN_VALUE,0);
        
    }
}
