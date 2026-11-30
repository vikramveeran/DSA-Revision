package Trees;


class TreeNode {

    int root;

    TreeNode left;
    TreeNode right;

    TreeNode(int root) {
        this.root = root;
    }
}
public class InvertTree {
    public static void main(String[] args) {
        
    }
    static TreeNode InvertTree(TreeNode root){
           if(root == null){
             return null;
           }
           TreeNode temp  = root.left;
            root.left = root.right;
            root.right = temp;

            InvertTree(root.left);
            InvertTree(root.right);

            return root;
    }

}

/*Complexity
- TC: O(n)
- SC: O(h) */

/*Pattern :- Recursive DFS */

/*Memory Trick 🔥
For every node:
Plain Text
1. Swap
2. Go Left
3. Go Right */

