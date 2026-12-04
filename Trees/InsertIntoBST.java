package Trees;

public class InsertIntoBST {
    public static void main(String[] args) {
        
    }
    public TreeNode insertIntoBST(TreeNode root, int val) {

        if (root == null) {
            return new TreeNode(val);
        }

        if (val < root.val) {

            root.left = insertIntoBST(root.left, val);

        } else {

            root.right = insertIntoBST(root.right, val);
        }

        return root;
    }
}

//BST-Insertion

/*Memory Trick

Think:

Plain Text
Searching for an empty parking spot.
 

Keep moving:

Plain Text
smaller → left
bigger → right */