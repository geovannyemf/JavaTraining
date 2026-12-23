package com.app.codechallenges.leetcode.reverselinkedlist;

class Node {
    int val;
    Node next;

    Node(int val) { this.val = val; }

    @Override
    public String toString() { return "Val=" + val; }
}

public class ReverseLinkedList {

    // Iterative -- O(n) time, O(1) space
    public static Node reverse(Node head) {
        Node reversed = null;
        Node current = head;
        while (current != null) {
            Node backup = current.next;
            current.next = reversed;
            reversed = current;
            current = backup;
        }
        return reversed;
    }

    public static Node reverse2(Node head) {
        Node previous = null;
        Node current = head;
        while(current != null){
            Node backup = current.next;
            current.next = previous;
            previous = current;
            current =backup;
        }
        return null;
    }

    // Recursive -- O(n) time, O(n) space (call stack)
    public static Node reverseRecursive(Node head) {
        if (head == null || head.next == null) return head;
        Node newHead = reverseRecursive(head.next);
        head.next.next = head;
        head.next = null;
        return newHead;
    }
}
