package top_interview_150.linked_list;

public class RotateList {
    ListNode rotateRight(ListNode head, int k) {
        if (head == null || k == 0) return head;
        ListNode left = head;
        ListNode right = head;

        int length = 0;
        while (right != null) {
            right = right.next;
            length++;
        }
        k = k % length;
        right = head;

        for (int i = 0; i < k; i++) right = right.next;
        while (right.next != null) {
            left = left.next;
            right = right.next;
        }

        right.next = head;
        head = left.next;
        left.next = null;

        return head;
    }
}
