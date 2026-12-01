package top_interview_150.linked_list;

import java.util.HashMap;
import java.util.Map;

public class LruCache2 {
    private final int capacity;
    private final Map<Integer, ListNode> map;
    private final ListNode previous;
    private final ListNode following;

    public LruCache2(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.previous = new ListNode(0, 0);
        this.following = new ListNode(0, 0);
        this.previous.next = following;
        this.following.previous = previous;
    }

    public int get(int key) {
        if (!map.containsKey(key)) {
            return -1;
        } else {
            ListNode head = map.get(key);
            moveToHead(head);
            return head.value;
        }
    }

    public void put(int key, int value) {
        if (!map.containsKey(key)) {
            ListNode head = new ListNode(key, value);
            map.put(key, head);
            addToHead(head);

            if (map.size() > capacity) {
                removeTail();
            }
        } else {
            ListNode head = map.get(key);
            head.value = value;
            map.put(key, head);
            moveToHead(head);
        }
    }

    private void addToHead(ListNode head) {
        head.next = previous.next;
        previous.next.previous = head;
        previous.next = head;
        head.previous = previous;
    }

    private void delete(ListNode node) {
        node.previous.next = node.next;
        node.next.previous = node.previous;
        node.next = null;
        node.previous = null;
    }

    private void moveToHead(ListNode head) {
        delete(head);
        addToHead(head);
    }

    private void removeTail() {
        ListNode tail = following.previous;
        delete(tail);
        map.remove(tail.key);
    }

    private static class ListNode {
        int key;
        int value;
        ListNode previous;
        ListNode next;

        ListNode(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
}
