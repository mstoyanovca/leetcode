package top_interview_150.bst;

public class KthSmallestElement {
    private int counter = 0;
    private int result = 0;

    // time complexity O(n)
    // space complexity O(h)
    int kthSmallest(TreeNode root, int k) {
        if (root == null) {
            return -1;
        }

        kthSmallest(root.left, k);
        counter++;
        if (counter == k) {
            result = root.val;
        }
        kthSmallest(root.right, k);

        return result;
    }
}
