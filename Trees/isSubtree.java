package Trees;
class TreeNode {

    int val;

    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class isSubtree {
    public static void main(String[] args) {
        
    }
    static boolean isSubtree(TreeNode root,TreeNode subTree){
         if(root == null){
             return false;
         }
         if(isSameTree(root,subTree)){
            return true;

         }
         return isSubtree(root.left,subTree) || isSubtree(root.left,subTree);
    }
    static boolean isSameTree(TreeNode p, TreeNode q) {

        if (p == null && q == null) {
            return true;
        }

        if (p == null || q == null) {
            return false;
        }

        if (p.val != q.val) {
            return false;
        }

        return isSameTree(p.left, q.left) &&
               isSameTree(p.right, q.right);
    }
}
//pattern ->  DFS + Tree Comparison

/*Subtree Problem
=
DFS Search
+
Same Tree Check */