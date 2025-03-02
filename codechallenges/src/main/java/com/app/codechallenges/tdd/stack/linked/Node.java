package com.app.codechallenges.tdd.stack.linked;

public class Node {
	Object value;
	Node next;
	int index;
	public Node(Object value) {
		this.value = value;
	}
	public Node(Object value, int index) {
		this.value = value;
		this.index = index;
	}
}
