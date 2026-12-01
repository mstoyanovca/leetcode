package top_interview_150.linked_list;

public class PartitionList {
    ListNode partition(ListNode head, int x) {
        if (head == null || head.next == null) return head;
        ListNode previous = new ListNode();
        previous.next = head;
        ListNode result = previous;

        while (head.next != null) {
            if (head.val < x) {
                previous = head;
                head = head.next;
            } else {
                while (head.next != null && head.next.val >= x) {
                    head = head.next;
                }
                if (head.next != null) {
                    ListNode next = head.next;
                    head.next = next.next;
                    next.next = previous.next;
                    previous.next = next;
                    previous = previous.next;
                }
            }
        }

        return result.next;
    }
}
