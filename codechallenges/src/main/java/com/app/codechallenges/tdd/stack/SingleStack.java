package com.app.codechallenges.tdd.stack;

import java.util.EmptyStackException;

public class SingleStack {
	
	Node top;
	
	public boolean isEmpty() {
		return top == null;
	}
	
	public void push(Object value) {
		Node newTop = new Node(value);
		newTop.next = top;
		top = newTop;
	}
	
	public Object peek() {
		return top == null ? null : top.value;
	}
	
	public Object pop() {
		if(top == null)
			throw new EmptyStackException();
		Object temp = top.value;
		top = top.next;
		return temp;
	}
	
	public boolean contains(Object value) {
		return true;
	}
	
	class Node {
		Node next;
		Object value;
		
		public Node(Object obj) {
			this.value = obj;
		}
	}
}
