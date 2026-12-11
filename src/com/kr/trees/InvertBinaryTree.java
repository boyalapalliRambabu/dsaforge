package com.kr.trees;

import java.util.LinkedList;
import java.util.Queue;

public class InvertBinaryTree {

	public static void main(String[] args) {

//        4
//       / \
//      2   7
//     / \ / \
//    1  3 6  9

//		TreeNode root = new TreeNode(4);
//
//		root.left = new TreeNode(7);
//		root.right = new TreeNode(2);
//
//		root.left.left = new TreeNode(1);
//		root.left.right = new TreeNode(3);
//
//		root.right.left = new TreeNode(6);
//		root.right.right = new TreeNode(9);
		Integer[] values = { 4, 7, 2, 1, 3, 6, 9 };

		TreeNode root = buildTree(values);
		print(root);

		TreeNode res = invert(root);
		print(res);
	}

	private static TreeNode invert(TreeNode root) {

		if (root == null) {
			return null;
		}

		TreeNode temp = root.left;
		root.left = root.right;
		root.right = temp;
		invert(root.left);
		invert(root.right);
		return root;
	}

	private static TreeNode buildTree(Integer[] val) {

		if (val == null || val.length == 0 || val[0] == null) {
			return null;
		}

		TreeNode root = new TreeNode(val[0]);

		Queue<TreeNode> queue = new LinkedList<>();

		queue.offer(root);

		int i = 1;
		while (!queue.isEmpty() && i < val.length) {

			TreeNode current = queue.poll();
			// Built left child
			if (i < val.length && val[i] != null) {
				current.left = new TreeNode(val[i]);
				queue.offer(current.left);
			}
			i++;

			// Built left child
			if (i < val.length && val[i] != null) {
				current.right = new TreeNode(val[i]);
				queue.offer(current.right);
			}
			i++;

		}
		return root;
	}

	public static void print(TreeNode root) {

		if (root == null) {
			System.out.println("Tree is empty");
		}

		Queue<TreeNode> queue = new LinkedList<TreeNode>();

		queue.offer(root);

		while (!queue.isEmpty()) {

			int size = queue.size();
			for (int i = 0; i < size; i++) {

				TreeNode current = queue.poll();
				System.out.print(current.val +" ");

				if (current.left != null) {
					queue.offer(root.left);
				}
				if (current.right != null) {
					queue.offer(root.right);
				}
			}
			System.out.println();
		}

	}
}
