package Trees;

public class Diameter {
    public static void main(String[] args) {
        
    }
    int diameter = 0;
    public int Diameter(TreeNode root){
        height(root);
        return diameter;
    }
    public int height(TreeNode root){
         
        int left = height(root.left);
        int right = height(root.right);

        diameter = Math.max(diameter, left + right);

        return 1 + Math.max(left, right);
    }
}

/*pattern:- DFS + Global Maximum*/

/*1. Get left height
2. Get right height
3. Update diameter = left + right
4. Return 1 + max(left,right)
 */

