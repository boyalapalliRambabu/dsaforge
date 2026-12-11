package com.kr.trees;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class DepthFirstSearch {

	public static void main(String[] args) {
		TreeNode root = new TreeNode(1);
		root.left = new TreeNode(2);
		root.right = new TreeNode(3);
		root.left.left = new TreeNode(4);
		root.left.right = new TreeNode(5);

		// DFS
		preOrder(root);
		System.out.println();
		inOrder(root);
		System.out.println();
		postOrder(root);
		// BFS

		List<List<Integer>> res = levelOrder(root);
		System.out.println(res);
	}

	private static List<List<Integer>> levelOrder(TreeNode root) {

		List<List<Integer>> result = new ArrayList<>();

		if (root == null)
			return result;

		Queue<TreeNode> queue = new LinkedList<>();
		queue.offer(root);

		while (!queue.isEmpty()) {

			int size = queue.size();

			List<Integer> level = new ArrayList<>();

			for (int i = 0; i < size; i++) {

				TreeNode current = queue.poll();
				level.add(current.val);
				if (current.left != null) {
					queue.offer(current.left);
				}
				if (current.right != null) {
					queue.offer(current.right);
				}

			}
			result.add(level);
		}

		return result;
	}

	private static void postOrder(TreeNode root) {

		if (root == null)
			return;
		postOrder(root.left);
		postOrder(root.right);
		System.out.print(root.val);
		System.out.print("->");

	}

	private static void inOrder(TreeNode root) {
		if (root == null)
			return;
		inOrder(root.left);
		System.out.print(root.val);
		System.out.print("->");
		inOrder(root.right);

	}

	private static void preOrder(TreeNode root) {

		if (root == null)
			return;
		System.out.print(root.val);
		System.out.print("->");
		preOrder(root.left);
		preOrder(root.right);

	}
}
