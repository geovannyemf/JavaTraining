package com.app.codechallenges.tdd.stack.linked;

import java.util.EmptyStackException;

public class LinkedStack {

	Node top;
	int size;
	int index = -1;

	public boolean isEmpty() {
		if (top == null)
			return true;
		return false;
	}

	public void push(Object newValue) {
		Node newTop = new Node(newValue, index++);
		newTop.next = top;
		top = newTop;
		size++;
	}

	public Object peek() {
		return isEmpty() ? null : top.value;
	}

	public Object pop() {
		if (top == null) {
			throw new EmptyStackException();
		}
		Object temp = top.value;
		top = top.next;
		size--;
		index--;
		return temp;
	}

	public boolean contains(Object obj) {
		Node current = top;

		while (current != null) {
			if (current.value == obj)
				return true;
			current = current.next;
		}
		return false;
	}

	public Object peek(int index) {
		Node current = top;

		while (current != null) {
			if (current.index == index)
				return current.value;
			current = current.next;
		}
		return null;
	}
}
