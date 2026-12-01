class Solution {
    public void inorder(TreeNode root,List<TreeNode> arr){
        if(root==null) return;
        inorder(root.left,arr);
        arr.add(root);
        inorder(root.right,arr);

    }
    public void recoverTree(TreeNode root) {
        List<TreeNode> arr=new ArrayList<>();
        inorder(root,arr);
        List<Integer> ans=new ArrayList<>();
        for(TreeNode node:arr){
            ans.add(node.val);
        }
        Collections.sort(ans);
        for(int i=0;i<arr.size();i++){
            arr.get(i).val=ans.get(i);
        }
    }
}