package top_interview_150.binary_tree;

import java.util.ArrayDeque;
import java.util.Queue;

public class PopulateNextRightPointer2 {
    // BFS
    // time complexity O(n)
    // space complexity O(n)
    // Suggestions: optimize space to O(1) by using previously established next pointers to traverse levels without a queue.
    Node connect(Node root) {
        Queue<Node> queue = new ArrayDeque<>();
        if (root != null) {
            queue.add(root);
        }

        while (!queue.isEmpty()) {
            int size = queue.size();
            Node current = queue.peek();

            for (int i = 0; i < size; i++) {
                current = queue.remove();
                Node next = queue.peek();
                current.next = next;

                if (current.left != null) {
                    queue.add(current.left);
                }
                if (current.right != null) {
                    queue.add(current.right);
                }
            }

            current.next = null;
        }

        return root;
    }

    // time complexity O(n)
    // space complexity O(1)
    Node connect2(Node root) {
        Node head = root;

        // outer loop, keeps track of the level
        while (head != null) {
            Node temp = new Node(101);
            Node firstNodeNextLevel = temp;

            // inner loop, keeps track of the node within a level
            while (head != null) {
                if (head.left != null) {
                    temp.next = head.left;
                    temp = head.left;
                }
                if (head.right != null) {
                    temp.next = head.right;
                    temp = head.right;
                }
                head = head.next;
            }
            head = firstNodeNextLevel.next;
        }

        return root;
    }
}
