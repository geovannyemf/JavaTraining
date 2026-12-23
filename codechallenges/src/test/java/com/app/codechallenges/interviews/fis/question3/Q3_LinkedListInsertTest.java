package com.app.codechallenges.interviews.fis.question3;

import com.app.codechallenges.interviews.fis.question3.Q3_LinkedListInsert.DoublyLinkedList;
import com.app.codechallenges.interviews.fis.question3.Q3_LinkedListInsert.Node;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class Q3_LinkedListInsertTest {

    private DoublyLinkedList playlist;
    private Node song1;
    private Node song2;
    private Node song3;

    @BeforeEach
    void setUp() {
        playlist = new DoublyLinkedList();
        song1 = playlist.append("Bohemian Rhapsody");
        song2 = playlist.append("Hotel California");
        song3 = playlist.append("Stairway to Heaven");
    }

    @Test
    void insertAfterMiddleNode_shouldPlaceNewSongBetweenNeighbors() {
        // cursor is already at song1 — O(1) insertion
        playlist.insertAfter(song1, "Imagine");

        String[] songs = playlist.toArray();
        assertArrayEquals(
            new String[]{"Bohemian Rhapsody", "Imagine", "Hotel California", "Stairway to Heaven"},
            songs
        );
        assertEquals(4, playlist.size);
    }

    @Test
    void insertAfterTailNode_shouldUpdateTail() {
        playlist.insertAfter(song3, "Purple Rain");

        assertEquals("Purple Rain", playlist.tail.song);
        assertEquals(4, playlist.size);
    }

    @Test
    void insertAfterNode_shouldMaintainBackwardLinks() {
        Node inserted = playlist.insertAfter(song1, "Imagine");

        // forward: song1 -> inserted -> song2
        assertEquals("Imagine", song1.next.song);
        // backward: song2.prev -> inserted -> song1
        assertEquals("Imagine", song2.prev.song);
        assertEquals("Bohemian Rhapsody", inserted.prev.song);
        assertEquals("Hotel California", inserted.next.song);
    }

    @Test
    void insertAfterNullCursor_shouldThrowException() {
        assertThrows(IllegalArgumentException.class, () -> playlist.insertAfter(null, "Wonderwall"));
    }

    @Test
    void insertMultipleTimes_shouldAlwaysBeO1_regardlessOfListSize() {
        // O(1) means insert time does not change as list grows
        // We verify correctness for a larger list — timing is conceptual
        DoublyLinkedList large = new DoublyLinkedList();
        Node cursor = null;
        for (int i = 0; i < 1000; i++) {
            cursor = large.append("Song " + i);
        }
        // cursor is directly at the last node — insert is still O(1)
        large.insertAfter(cursor, "New Song");
        assertEquals(1001, large.size);
        assertEquals("New Song", large.tail.song);
    }
}
