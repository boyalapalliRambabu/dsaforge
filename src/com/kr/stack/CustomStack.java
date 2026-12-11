package com.kr.stack;

public class CustomStack {

	private int[] arr;
	private int top;
	private int capacity;

	public CustomStack(int capacity) {
		this.capacity = capacity;
		this.arr = new int[capacity];
		top = -1;
	}

	// Insert to into stack
	public void push(int value) {
		if (top == capacity - 1) {
			throw new RuntimeException("Stack Overflow");
		}
		top++;
		arr[top] = value;
	}

	// Remove from stack
	public int pop() {
		if (isEmpty()) {
			throw new RuntimeException("Stack Underflow");
		}
		int value = arr[top];
		top--;
		return value;
	}

	// Read from stack
	public int peek() {
		if (isEmpty()) {
			throw new RuntimeException("Stack is Empty");
		}
		return arr[top];
	}

	private boolean isEmpty() {
		return top == -1;
	}

	public int size() {
		return top + 1;
	}

	public static void main(String[] args) {
		CustomStack stack = new CustomStack(5);
		stack.push(10);
		stack.push(20);
		stack.push(30);
		System.out.println(stack.peek());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.peek());
		System.out.println(stack.size());

	}
}
