package com.kr.linkedlist;

import java.util.HashSet;
import java.util.Set;

public class LinkedListCycle {
	public static void main(String[] args) {

		Node first = new Node(1);
		Node second = new Node(2);
		Node thrid = new Node(3);
		Node fourth = new Node(4);
		first.next = second;
		second.next = thrid;
		thrid.next = fourth;

		// Creating cycle: 4 pointing back to 2

		fourth.next = second;

//		brute
		boolean ans = hasCycle(first);
		System.out.println(ans);

//		optimal
		boolean ans1 = hasCycle1(first);
		System.out.println(ans1);
	}

	private static boolean hasCycle(Node head) {

		Set<Node> seen = new HashSet<>();

		Node current = head;

		while (current != null) {
			if (seen.contains(current)) {
				return true;
			}

			seen.add(current);
			current = current.next;
		}

		return false;
	}

	private static boolean hasCycle1(Node node) {

		Node slow = node;
		Node fast = node;

		while (fast != null && fast.next != null) {

			// move slow one step
			slow = slow.next;
			// move fast two steps
			fast = fast.next.next;
			if (slow == fast) {
				return true;
			}
		}

		return false;
	}
}
