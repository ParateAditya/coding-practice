package DSA.Tree.BinaryTree;
import DSA.Tree.TreeNode;

public class LCA {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root == null || root.val == p.val || root.val == q.val){
            return root;
        }

        TreeNode left = lowestCommonAncestor(root.left  , p , q);
        TreeNode right = lowestCommonAncestor(root.right  , p , q);

        if(left != null && right != null)return root;
        else if(left != null) return left;

        return right;

    }
}