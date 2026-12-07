package top_interview_150.binary_tree;

public class CountTreeNodes {
    int countNodes(TreeNode root) {
        if (root == null) return 0;
        return 1 + countNodes(root.left) + countNodes(root.right);
    }
}
