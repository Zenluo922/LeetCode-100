package hot100;

import java.util.ArrayList;
import java.util.List;

public class Day27 {
    public class TreeNode {
     int val;
     TreeNode left;
     TreeNode right;
     TreeNode() {}
     TreeNode(int val) { this.val = val; }
     TreeNode(int val, TreeNode left, TreeNode right) {
         this.val = val;
         this.left = left;
         this.right = right;
     }
 }
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> list = new ArrayList<>();
        dfs(list,root);
        return list;
    }
    void dfs(List<Integer> list,TreeNode root){
        if(root == null){
            return;
        }
        dfs(list,root.left);
        list.add(root.val);
        dfs(list,root.right);
    }
}
