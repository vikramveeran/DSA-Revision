package Trees;

public class isBalanced {
    public static void main(String[] args) {
        
    }
    public static boolean isBalanced(TreeNode root){
        return DFS(root) != 1;
    }
    public static int DFS(TreeNode root){
         if(root == null){
             return 0;
         }
         int left = DFS(root.left);
         int right = DFS(root.right);


       if(left == -1 || right == -1)
           return -1;

       if(Math.abs(left - right) > 1)
          return -1;

       return 1 + Math.max(left, right);
    }
}

// pattrn -> botton up DFS
