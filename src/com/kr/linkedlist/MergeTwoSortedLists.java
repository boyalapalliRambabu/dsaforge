package com.kr.linkedlist;

public class MergeTwoSortedLists {

	public static void main(String[] args) {
		Node list1 = buildList(new int[] { 2, 5, 8 });
		Node list2 = buildList(new int[] { 1, 3, 9 });
		Node result = mergeTwoSortedLists(list1, list2);

		print(result);

	}

	private static void print(Node result) {
		Node current = result;
		while (current != null) {
			System.out.print(current.data);
			if (current.next != null) {
				System.out.print(" ");
			}
			current = current.next;
		}
	}

	private static Node mergeTwoSortedLists(Node list1, Node list2) {
		Node dummy = new Node(0);
		Node tail = dummy;

		while (list1 != null && list2 != null) {

			if (list1.data <= list2.data) {
				tail.next = list1;
				list1 = list1.next;
			} else {
				tail.next = list2;
				list2 = list2.next;
			}
			tail = tail.next;
		}

		if (list1 != null) {
			tail.next = list1;
		} else {
			tail.next = list2;
		}
		return dummy.next;
	}

	private static Node buildList(int[] arr) {
		Node dummy = new Node(-1);
		Node tail = dummy;
		for (int val : arr) {
			tail.next = new Node(val);
			tail = tail.next;
		}
		return dummy.next;
	}

}
