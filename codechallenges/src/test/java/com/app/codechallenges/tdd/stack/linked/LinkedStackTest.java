package com.app.codechallenges.tdd.stack.linked;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import java.util.EmptyStackException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import com.app.codechallenges.tdd.stack.linked.LinkedStack;
import com.app.codechallenges.tdd.stack.linked.Node;

public class LinkedStackTest {
	
	LinkedStack customLinkedStack;
	
	@BeforeEach
	private void before() {
		customLinkedStack = new LinkedStack();
	}
	
	@Test
	public void isEmptyTrue_WhenInitialize() {
		boolean result = customLinkedStack.isEmpty();
		assertTrue(result);
	}
	
	@Test
	public void isEmptyFalse_WhenPush() {
		customLinkedStack.push(new Node(1));
		assertFalse(customLinkedStack.isEmpty());
	}
	
	@Test
	public void peek_returnNull_whenIsEmpty() {
		assertNull(customLinkedStack.peek());
	}
	
	@Test
	public void peek_returntopvalue_whenpush()
	{
		customLinkedStack.push(new Node(1));
		assertNotNull(customLinkedStack.peek());
	}
	
	@Test
	public void pop_returnLastValue_whenpush() {
		customLinkedStack.push(1);
		assertEquals(1, customLinkedStack.pop());
	}
	
	@Test
	public void pop_throwsNullPointer_whenisempty() {
		assertThrows(EmptyStackException.class, () -> customLinkedStack.pop());
	}
	
	@Test
	public void peek_returnnull_whenpushandpop() {
		customLinkedStack.push(1);
		customLinkedStack.pop();
		assertNull(customLinkedStack.peek());
	}
	
	@Test
	public void isEmpty_returnTrue_afterpop() {
		customLinkedStack.push(1);
		customLinkedStack.pop();
		assertTrue(customLinkedStack.isEmpty());
	}
	
	@Test
	public void returnfirstvalue_pushtwice_popone_thenpeek() {
		customLinkedStack.push(1);
		customLinkedStack.push(2);
		customLinkedStack.pop();
		assertEquals(1, customLinkedStack.peek());
	}
	
	
	@Test
	public void returntrue_containsvalue() {
		customLinkedStack.push(1);
		customLinkedStack.push(2);
		customLinkedStack.push(3);
		assertTrue(customLinkedStack.contains(2));
	}
	
	@Test
	public void returnfalse_constainsvalue() {
		customLinkedStack.push(1);
		customLinkedStack.push(2);
		customLinkedStack.push(3);
		assertFalse(customLinkedStack.contains(0));
	}
	
	@Test
	public void peek_returnvalue_byindex() {
		customLinkedStack.push(1);
		customLinkedStack.push(2);
		customLinkedStack.push(3);
		assertEquals(3, customLinkedStack.peek(1));
	}
	
	@Test
	public void peek_returnnull_byindex_whennotfound() {
		customLinkedStack.push(1);
		customLinkedStack.push(2);
		customLinkedStack.push(3);
		assertNull(customLinkedStack.peek(10));
	}
}
