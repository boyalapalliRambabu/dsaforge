package com.kr.trees;

import java.util.concurrent.CountDownLatch;

public class TreeNode {
	int val;
	TreeNode left;
	TreeNode right;

	public TreeNode() {
	}

	public TreeNode(int val) {
		this.val = val;
	}

	public TreeNode(int val, TreeNode left, TreeNode right) {
		this.val = val;
		this.left = left;
		this.right = right;
	}

	public static void main(String[] args) {
		TreeNode root = new TreeNode(10);
		root.left = new TreeNode(5);
		root.right = new TreeNode(15);
		System.out.println(root.val);
		System.out.println(countNodes(root));
	}

	public static int countNodes(TreeNode root) {

		if (root == null) {
			return 0;
		}

		int leftCount = countNodes(root.left);
		int rightCount = countNodes(root.right);
		return 1 + leftCount + rightCount;
	}
}
