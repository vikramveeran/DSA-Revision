package Trees;

import java.util.ArrayList;
import java.util.List;

class TreeNode {

    int val;

    TreeNode left;
    TreeNode right;

    TreeNode(int val) {
        this.val = val;
    }
}
public class Preorder {
    public static void main(String[] args) {
          
    }
    public List<Integer> preorderTraversal(TreeNode root) {

        List<Integer> result = new ArrayList<>();

        preorder(root, result);

        return result;
    }

    private void preorder(TreeNode root, List<Integer> result) {

        if (root == null) {
            return;
        }

        result.add(root.val);

        preorder(root.left, result);

        preorder(root.right, result);
    }
}