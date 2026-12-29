class Solution {
    public void helper(TreeNode root, int targetSum ,List<Integer> path, List<List<Integer>> ans){
        if(root == null) return ;
        path.add(root.val);
        if(root.left==null && root.right==null){
            if(root.val==targetSum){
                ans.add(new ArrayList(path));
            }
        }
                helper(root.left, targetSum - root.val, path, ans);
        helper(root.right, targetSum - root.val, path, ans);
        path.remove(path.size()-1);
    }
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> ans = new ArrayList<>();
         List<Integer> path   = new ArrayList<>();
         helper( root , targetSum ,path, ans );
         return ans;
    }
}