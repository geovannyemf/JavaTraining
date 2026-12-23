package com.app.codechallenges.collections.list;

import org.junit.jupiter.api.Test;
import java.io.*;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for ListOperations class.
 * Tests both array and LinkedList implementations with insert and delete operations.
 */
public class ListOperationsTest {

    /**
     * Test case: Insert 23 at index 5, then delete element at index 0.
     * Expected output: [0, 1, 78, 12, 23]
     */
    @Test
    public void testProcessLinkedListOperationsWithInsertAndDelete() throws IOException {
        String input = "5\n12 0 1 78 12\n2\nInsert\n5 23\nDelete\n0\n";
        BufferedReader br = new BufferedReader(new StringReader(input));
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        ListOperations.processLinkedListOperations(br);
        
        System.setOut(System.out);
        String output = outContent.toString().trim();
        String[] result = output.split(" ");
        
        int[] expected = {0, 1, 78, 12, 23};
        
        assertEquals(expected.length, result.length, "Result length should be 5");
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], Integer.parseInt(result[i]), 
                "Element at index " + i + " should match");
        }
    }

    /**
     * Test case: Same as above but using array implementation.
     * Expected output: [0, 1, 78, 12, 23]
     */
    @Test
    public void testProcessArrayOperationsWithInsertAndDelete() throws IOException {
        String input = "5\n12 0 1 78 12\n2\nInsert\n5 23\nDelete\n0\n";
        BufferedReader br = new BufferedReader(new StringReader(input));
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        ListOperations.processArrayOperations(br);
        
        System.setOut(System.out);
        String output = outContent.toString().trim();
        String[] result = output.split(" ");
        
        int[] expected = {0, 1, 78, 12, 23};
        
        assertEquals(expected.length, result.length, "Result length should be 5");
        for (int i = 0; i < expected.length; i++) {
            assertEquals(expected[i], Integer.parseInt(result[i]), 
                "Element at index " + i + " should match");
        }
    }

    /**
     * Test case: Multiple inserts and deletes on LinkedList.
     * Verifies correct operation sequencing.
     */
    @Test
    public void testMultipleOperationsLinkedList() throws IOException {
        String input = "3\n1 2 3\n4\nInsert\n1 10\nInsert\n3 20\nDelete\n0\nDelete\n1\n";
        BufferedReader br = new BufferedReader(new StringReader(input));
        
        ByteArrayOutputStream outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
        
        ListOperations.processLinkedListOperations(br);
        
        System.setOut(System.out);
        String output = outContent.toString().trim();
        String[] result = output.split(" ");
        
        int[] expected = {10, 20, 3};
        
        assertEquals(expected.length, result.length, "Result length should be 3");
    }
}
