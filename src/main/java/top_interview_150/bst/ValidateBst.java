package top_interview_150.bst;

public class ValidateBst {
    private long previous = Long.MIN_VALUE;

    // time complexity O(n)
    // space complexity O(h)
    boolean isValidBST(TreeNode root) {
        if (root == null) return true;

        boolean left = isValidBST(root.left);
        if (root.val <= previous) return false;
        previous = root.val;
        boolean right = isValidBST(root.right);

        return left && right;
    }
}
