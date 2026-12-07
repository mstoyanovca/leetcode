package top_interview_150.binary_tree_bfs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversal {
    List<List<Integer>> levelOrder(TreeNode root) {
        final Queue<TreeNode> bfs = new ArrayDeque<>();
        if (root != null) bfs.add(root);
        final List<List<Integer>> result = new ArrayList<>();

        while (!bfs.isEmpty()) {
            int size = bfs.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode current = bfs.remove();
                level.add(current.val);

                if (current.left != null) bfs.add(current.left);
                if (current.right != null) bfs.add(current.right);
            }

            result.add(level);
        }

        return result;
    }
}
