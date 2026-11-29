package top_interview_150.linked_list;

public class ReverseLinkedList2 {
    ListNode reverseBetween(ListNode head, int left, int right) {
        ListNode previous = new ListNode();
        previous.next = head;
        ListNode result = previous;

        for (int i = 1; i < left; i++) {
            previous = head;
            head = head.next;
        }

        for (int i = left; i < right; i++) {
            ListNode next = head.next;
            head.next = next.next;
            next.next = previous.next;
            previous.next = next;
        }

        return result.next;
    }
}
