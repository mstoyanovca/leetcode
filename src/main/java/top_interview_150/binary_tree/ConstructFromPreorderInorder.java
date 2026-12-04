package top_interview_150.binary_tree;

import java.util.HashMap;
import java.util.Map;

public class ConstructFromPreorderInorder {
    private int preorderIndex;
    private final Map<Integer, Integer> inorderMap = new HashMap<>();

    // preorder gives the root first
    // postorder gives the root last
    // inorder allows to split the tree into left and right subtrees, based on the root's position
    // time complexity O(n)
    // space complexity O(n)
    TreeNode buildTree(int[] preorder, int[] inorder) {
        int n = inorder.length;
        preorderIndex = 0;
        for (int i = 0; i < n; i++) inorderMap.put(inorder[i], i);

        return buildSubTree(preorder, 0, n - 1);
    }

    private TreeNode buildSubTree(int[] preorder, int subtreeStart, int subtreeEnd) {
        if (subtreeStart > subtreeEnd) return null;

        int rootVal = preorder[preorderIndex];
        preorderIndex++;
        int inorderIndex = inorderMap.get(rootVal);

        TreeNode root = new TreeNode(rootVal);
        // don't swap next 2 lines:
        root.left = buildSubTree(preorder, subtreeStart, inorderIndex - 1);
        root.right = buildSubTree(preorder, inorderIndex + 1, subtreeEnd);

        return root;
    }
}
