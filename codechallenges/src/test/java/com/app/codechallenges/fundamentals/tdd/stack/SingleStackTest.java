package com.app.codechallenges.fundamentals.tdd.stack;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.EmptyStackException;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.app.codechallenges.tdd.stack.SingleStack;

public class SingleStackTest {

	SingleStack single;
	
	@BeforeEach
	public void beforeAll() {
		single = new SingleStack();
	}
	
	@Test
	public void stack_isEmpty_true_when_create() {
		assertTrue(single.isEmpty());
	}
	
	@Test
	public void stack_isEmpty_false_when_push() {
		single.push(1);
		assertFalse(single.isEmpty());
	}
	
	@Test
	public void peek_return_null_when_stack_isEmpty() {
		assertNull(single.peek());
	}
	
	@Test
	public void peek_returntop_value_when_push() {
		single.push(1);
		assertEquals(1,single.peek());
	}
	
	@Test
	public void pop_return_top_value_when_push() {
		single.push(1);
		assertEquals(1, single.pop());
	}
	
	@Test
	public void pop_throw_empty_stack_when_isEmpty() {
		assertThrows(EmptyStackException.class, () -> single.pop());
	}
	
	@Test
	public void peek_return_null_when_push_and_pop() {
		single.push(1);
		single.pop();
		assertNull(single.peek());
	}
	
	@Test
	public void stack_isEmpty_when_push_and_pop() {
		single.push(1);
		single.pop();
		assertTrue(single.isEmpty());
	}
	
	@Test
	public void return_firstvalue_push_twice_pop_once() {
		single.push(1);
		single.push(2);
		single.pop();
		assertEquals(1, single.peek());
	}
	
	@Test
	public void contains_return_value_if_exist() {
		single.push(1);
		single.push(2);
		single.push(3);
		single.push(4);
		assertTrue(single.contains(2));
		
	}
	
}
