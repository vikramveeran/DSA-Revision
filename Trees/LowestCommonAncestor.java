package Trees;

public class LowestCommonAncestor {
    public static void main(String[] args) {
        
    }
    static TreeNode lowestCommonAncestor(TreeNode root,TreeNode p, TreeNode q){
         if(p.val < root.val && q.val < root.val){
             
            return lowestCommonAncestor(root.left, p, q);
        }

        if (p.val > root.val && q.val > root.val) {

            return lowestCommonAncestor(root.right, p, q);
        }

        return root;
         }
    }
//patttern :- BST Properties

/*Both Left  -> Go Left
Both Right -> Go Right
Split      -> Found LCA */

