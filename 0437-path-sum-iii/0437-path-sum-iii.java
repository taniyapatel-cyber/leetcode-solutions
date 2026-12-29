
class Solution {
    public int path(TreeNode root, long targetSum){
        if(root==null) return 0;
        int count =0;
        if((long)(root.val) == targetSum ) count++;
        return count + path(root.left,targetSum-(long)(root.val)) + path(root.right,targetSum-(long)(root.val));
    }
    public int pathSum(TreeNode root, int targetSum) {
         if(root==null) return 0;
         int count = path(root, (long )targetSum);
         count += (pathSum(root.left,targetSum) + pathSum(root.right,targetSum));
         return count;
    }
}