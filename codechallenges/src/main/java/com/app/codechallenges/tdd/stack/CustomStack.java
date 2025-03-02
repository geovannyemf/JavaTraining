package com.app.codechallenges.tdd.stack;

public class CustomStack {
	private int size = 100;
	int items[] = new int[size];
	int top=-1;
	
	private boolean isEmpty() {
		return top < 0;
	}
	
	private void push(int element) {
		if(top==size-1) {
			System.out.println("Stack overflow");
			return;
		} else {
			items[top]=element;
		}
	}
	
	private int pop() {
		if(isEmpty()) {
			return -1;
		} else {
			int temp = items[top];
			items[top]=-1;
			return temp;
		}
	}
	
	private int peek() {
		if(isEmpty()) {
			return 0;
		} 
		return items[top];
	}

}
