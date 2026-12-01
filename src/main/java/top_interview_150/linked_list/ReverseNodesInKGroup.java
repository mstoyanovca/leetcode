package top_interview_150.linked_list;

public class ReverseNodesInKGroup {
    // time complexity O(n)
    // space complexity O(1)
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode previous = new ListNode();
        previous.next = head;
        ListNode result = previous;

        int length = 0;
        ListNode current = head;
        while (current != null) {
            length++;
            current = current.next;
        }

        int group = 1;
        while (group * k <= length) {
            for (int i = 1; i < k; i++) {
                ListNode next = head.next;
                head.next = next.next;
                next.next = previous.next;
                previous.next = next;
            }
            previous = head;
            head = head.next;
            group++;
        }

        return result.next;
    }
}
