package leet_code_75.linked_list;

public class ReverseLinkedList {
    ListNode reverseList(ListNode head) {
        ListNode previous = new ListNode();
        previous.next = head;

        while (head != null && head.next != null) {
            ListNode next = head.next;
            head.next = next.next;
            next.next = previous.next;
            previous.next = next;
        }

        return previous.next;
    }
}
