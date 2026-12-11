package com.kr.linkedlist;

public class RemoveNthNodeFromEndOfList {

	public static void main(String[] args) {

		Node head = buildList(new int[] { 1, 2, 3, 4, 5 });
		System.out.println("Before removing");
		print(head);

		int n = 2;
		head = removeNthNodeFromEndOfList(head, n);
		System.out.println("After rem");
		print(head);

	}

	private static Node removeNthNodeFromEndOfList(Node head, int n) {

		Node dummy = new Node(0);
		dummy.next = head;

		Node fast = dummy;
		Node slow = dummy;

		for (int i = 0; i < n; i++) {
			fast = fast.next;
		}

		while (fast.next != null) {
			fast = fast.next;
			slow = slow.next;
		}

		slow.next = slow.next.next;
		return dummy.next;
	}

	private static void print(Node head) {
		Node current = head;

		while (current != null) {
			System.out.print(current.data);
			if (current.next != null) {
				System.out.print(" ");
			}
			current = current.next;
		}

	}

	private static Node buildList(int[] arr) {
		Node dummy = new Node(0);
		Node tail = dummy;
		for (int val : arr) {
			tail.next = new Node(val);
			tail = tail.next;
		}
		return dummy.next;
	}

}
