package top_interview_150.binary_tree_bfs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class RightSideView {
    List<Integer> rightSideView(TreeNode root) {
        final Queue<TreeNode> bfs = new ArrayDeque<>();
        if (root != null) bfs.add(root);
        final List<Integer> result = new ArrayList<>();

        while (!bfs.isEmpty()) {
            int size = bfs.size();

            for (int i = 0; i < size; i++) {
                TreeNode current = bfs.remove();
                if (i == 0) result.add(current.val);

                if (current.right != null) bfs.add(current.right);
                if (current.left != null) bfs.add(current.left);
            }
        }

        return result;
    }
}
