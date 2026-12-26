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
    public boolean isSame(TreeNode p,TreeNode q){
        if(p==q)return true;
        if(p==null || q==null)return false;
        if(p.val!=q.val)return false;
        return isSame(p.left,q.left) && isSame(p.right,q.right);
    }
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
          if(root==null && subRoot==null)return true;
          if((root==null && subRoot!=null) ||(root!=null && subRoot==null))return false;
          boolean curr=isSame(root,subRoot);
          boolean left=isSame(root.left,subRoot);
          boolean right=isSame(root.right,subRoot);
          return (left ||right||curr||isSubtree(root.left,subRoot)||isSubtree(root.right,subRoot));

    }
}
