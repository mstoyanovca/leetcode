package top_interview_150.binary_tree_bfs;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class ZigzagLevelOrderTraversal {
    List<List<Integer>> zigzagLevelOrder(TreeNode root) {
        boolean leftToRight = true;
        final Queue<TreeNode> bfs = new ArrayDeque<>();
        if (root != null) {
            bfs.offer(root);
        }
        final List<List<Integer>> result = new ArrayList<>();

        while (!bfs.isEmpty()) {
            int size = bfs.size();
            List<Integer> level = new ArrayList<>();

            for (int i = 0; i < size; i++) {
                TreeNode current = bfs.poll();
                level.add(current.val);

                if (current.left != null) {
                    bfs.add(current.left);
                }
                if (current.right != null) {
                    bfs.add(current.right);
                }
            }

            result.add(leftToRight ? level : level.reversed());
            leftToRight = !leftToRight;
        }

        return result;
    }
}
