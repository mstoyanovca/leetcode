package top_interview_150.linked_list;

public class RemoveNthNodeFromEndOfList {
    ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode previous = new ListNode();
        previous.next = head;
        ListNode result = previous;

        for (int i = 1; i < n; i++) head = head.next;

        while (head.next != null) {
            head = head.next;
            previous = previous.next;
        }
        previous.next = previous.next.next;

        return result.next;
    }
}
