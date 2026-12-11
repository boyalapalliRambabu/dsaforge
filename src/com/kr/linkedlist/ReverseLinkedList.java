package com.kr.linkedlist;

public class ReverseLinkedList {

	public static void main(String[] args) {
		int arr[] = { 10, 20, 30, 40, 50 };
		Node head = buildList(arr);
		print(head);
		head = reverse(head);
		System.out.println("-------------");
		print(head);
	}

	private static Node reverse(Node head) {

		Node prev = null;
		Node current = head;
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
