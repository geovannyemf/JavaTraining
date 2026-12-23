package com.app.codechallenges.interviews.fis.question3;

/**
 * Q3 - Doubly Linked List Insertion at Cursor Position
 *
 * Question: A music streaming app stores songs in a doubly linked list.
 * A cursor already points to the node after which a new song must be inserted.
 * What is the time complexity?
 *
 * Answer: O(1) - The cursor is already at the insertion point.
 * No traversal needed. Only 4 pointer redirections regardless of list size.
 *
 * Incorrect options:
 *   O(n)       - would apply if we had to search for the node first
 *   O(log2n)   - typical of binary search / balanced trees
 *   O(nlog2n)  - typical of efficient sorting algorithms
 */
public class Q3_LinkedListInsert {

    static class Node {
        String song;
        Node prev;
        Node next;

        Node(String song) {
            this.song = song;
        }
    }

    static class DoublyLinkedList {
        Node head;
        Node tail;
        int size;

        /**
         * Inserts a new song immediately after the given cursor node.
         *
         * Time complexity: O(1) - cursor is already known, only pointer updates needed.
         * Space complexity: O(1) - only one new node created.
         *
         * @param cursor the node after which the new song is inserted
         * @param song   the song title to insert
         * @return the newly created node
         */
        Node insertAfter(Node cursor, String song) {
            if (cursor == null) throw new IllegalArgumentException("Cursor cannot be null");

            Node newNode = new Node(song);

            // Step 1: wire new node to its neighbors
            newNode.prev = cursor;
            newNode.next = cursor.next;

            // Step 2: wire neighbors back to new node
            if (cursor.next != null) {
                cursor.next.prev = newNode;
            } else {
                tail = newNode; // inserted at the end
            }
            cursor.next = newNode;

            size++;
            return newNode;
        }

        /** Appends a song to the end of the list. */
        Node append(String song) {
            Node newNode = new Node(song);
            if (head == null) {
                head = tail = newNode;
            } else {
                newNode.prev = tail;
                tail.next = newNode;
                tail = newNode;
            }
            size++;
            return newNode;
        }

        /** Returns songs in order as a String array. */
        String[] toArray() {
            String[] result = new String[size];
            Node current = head;
            int i = 0;
            while (current != null) {
                result[i++] = current.song;
                current = current.next;
            }
            return result;
        }
    }
}
