package com.app.codechallenges.leetcode.reverselinkedlist;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ReverseLinkedListTest {

    private Node build(int... vals) {
        Node dummy = new Node(0);
        Node cur = dummy;
        for (int v : vals) { cur.next = new Node(v); cur = cur.next; }
        return dummy.next;
    }

    private int[] toArray(Node head) {
        java.util.List<Integer> list = new java.util.ArrayList<>();
        while (head != null) { list.add(head.val); head = head.next; }
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    // --- Iterative ---

    @Test void reverse_fiveNodes() {
        assertArrayEquals(new int[]{5,4,3,2,1}, toArray(ReverseLinkedList.reverse(build(1,2,3,4,5))));
    }

    @Test void reverse_twoNodes() {
        assertArrayEquals(new int[]{2,1}, toArray(ReverseLinkedList.reverse(build(1,2))));
    }

    @Test void reverse_singleNode() {
        assertArrayEquals(new int[]{1}, toArray(ReverseLinkedList.reverse(build(1))));
    }

    @Test void reverse_empty() {
        assertNull(ReverseLinkedList.reverse(null));
    }

    // --- Recursive ---

    @Test void reverseRecursive_fiveNodes() {
        assertArrayEquals(new int[]{5,4,3,2,1}, toArray(ReverseLinkedList.reverseRecursive(build(1,2,3,4,5))));
    }

    @Test void reverseRecursive_singleNode() {
        assertArrayEquals(new int[]{1}, toArray(ReverseLinkedList.reverseRecursive(build(1))));
    }

    @Test void reverseRecursive_empty() {
        assertNull(ReverseLinkedList.reverseRecursive(null));
    }
}
