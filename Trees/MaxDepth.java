package Trees;

class TreeNode {

    int root;

    TreeNode left;
    TreeNode right;

    TreeNode(int root) {
        this.root = root;
    }
}
public class MaxDepth {
    public static void main(String[] args) {
        
    }
    static int MaxDepth(TreeNode root){
         if(root == null){
             return 0;
         }
      int left = MaxDepth(root.left);
      int right = MaxDepth(root.right);

      return 1 + Math.max(left, right);
    }
}



/*Complexity
- TC: O(n)
- SC: O(h) */

/*PATTERN 5: DFS – Bottom-Up */

/*null returns 0
leaf returns 1
parent returns
1 + max(leftDepth, rightDepth) */

