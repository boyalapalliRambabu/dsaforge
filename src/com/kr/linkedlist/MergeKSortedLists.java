package com.kr.linkedlist;

import java.util.Comparator;
import java.util.PriorityQueue;

public class MergeKSortedLists {

	public static void main(String[] args) {

		Node[] lists = new Node[3];

		lists[0] = buildList(new int[] { 1, 4, 5 });
		lists[1] = buildList(new int[] { 1, 3, 4 });
		lists[2] = buildList(new int[] { 2, 6 });

		Node ans = merageKList(lists);

		print(ans);

	}

	private static void print(Node ans) {

		Node current = ans;

		while (current != null) {
			System.out.print(current.data);
			if (current.next != null) {
				System.out.print(" ");
			}
			current = current.next;
		}

	}

	private static Node merageKList(Node[] lists) {

		PriorityQueue<Node> pq = new PriorityQueue<>(Comparator.comparingInt(node -> node.data));

		for (Node node : lists) {
			if (node != null) {
				pq.offer(node);
			}
		}
		Node dummy = new Node(-1);
		Node tail = dummy;

		while (!pq.isEmpty()) {

			Node smallNode = pq.poll();

			Node next = smallNode.next;

			smallNode.next = null;

			tail.next = smallNode;
			tail = tail.next;

			if (next != null) {
				pq.offer(next);
			}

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
