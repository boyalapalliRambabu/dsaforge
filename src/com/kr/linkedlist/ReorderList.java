package com.kr.linkedlist;

public class ReorderList {

	public static void main(String[] args) {

		Node head = buildList(new int[] { 1, 2, 3, 4, 5 });

		System.out.println("Before reorder");

		print(head);

		head = reorderList(head);
		System.out.println();
		System.out.println("After reorder");
		print(head);
	}

	private static Node reorderList(Node head) {

		Node slow = head;
		Node fast = head;

		while (fast.next != null && fast.next.next != null) {
			slow = slow.next;
			fast = fast.next.next;
		}

		Node second = slow.next;
		slow.next = null;

		second = reverse(second);

		Node first = head;
		while (second != null) {
			Node firstNext = first.next;
			Node secondNext = second.next;

			first.next = second;
			second.next = firstNext;

			first = firstNext;
			second = secondNext;
		}

		return head;
	}

	private static Node reverse(Node second) {

		Node prev = null;
		Node current = second;

		while (current != null) {
			Node next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}

		return prev;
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
