package top_interview_150.bst;

public class MinimumAbsoluteDifference {
    private int minAbsDiff = Integer.MAX_VALUE;
    private int previous = Integer.MAX_VALUE;

    int getMinimumDifference(TreeNode root) {
        inorder(root);
        return minAbsDiff;
    }

    private void inorder(TreeNode current) {
        if (current == null) {
            return;
        }

        inorder(current.left);
        minAbsDiff = Math.min(minAbsDiff, Math.abs(current.val - previous));
        previous = current.val;
        inorder(current.right);
    }
}
