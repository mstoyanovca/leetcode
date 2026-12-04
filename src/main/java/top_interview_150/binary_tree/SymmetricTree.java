package top_interview_150.binary_tree;

public class SymmetricTree {
    boolean isSymmetric(TreeNode root) {
        if (root == null) return true;

        return areSymmetric(root.left, root.right);
    }

    private boolean areSymmetric(TreeNode p, TreeNode q) {
        if (p == null || q == null) return p == null && q == null;

        return p.val == q.val && areSymmetric(p.left, q.right) && areSymmetric(p.right, q.left);
    }
}
