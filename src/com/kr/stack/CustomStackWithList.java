package com.kr.stack;

public class CustomStackWithList {

	private Node head;
	private int size;

	public CustomStackWithList() {
		size = 0;
	}

	// Insert element into stack
	public void push(int val) {
		Node newNode = new Node(val);
		newNode.next = head;
		head = newNode;
		size++;
	}

	// Remove from stack
	public int pop() {
		if (isEmpty()) {
			throw new RuntimeException("Stock is underflow");
		}

		int value = head.data;
		head = head.next;
		size--;

		return value;
	}

	// To get top value
	public int peek() {
		if (isEmpty()) {
			throw new RuntimeException("Stock is Empty");
		}
		return head.data;
	}

	private boolean isEmpty() {
		return head == null;
	}

	public int size() {
		return size;
	}

	public static void main(String[] args) {
		CustomStackWithList stack = new CustomStackWithList();

		stack.push(10);
		stack.push(20);
		stack.push(30);
		System.out.println(stack.size());
		System.out.println(stack.peek());
		System.out.println(stack.pop());
		System.out.println(stack.pop());
		System.out.println(stack.peek());
		System.out.println(stack.size());

	}
}
