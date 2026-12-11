package com.kr.stack;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class ValidParentheses {
	public static void main(String[] args) {

		String str = "{[()]}";

		// brute
		boolean ans1 = solution(str);
		System.out.println(ans1);

		boolean ans2 = solution1(str);
		System.out.println(ans2);

		boolean ans3 = solution2(str);
		System.out.println(ans3);

	}

	private static boolean solution2(String str) {

		Deque<Character> deque = new ArrayDeque<>();

		for (char ch : str.toCharArray()) {
			if (ch == '(') {
				deque.push(')');
			} else if (ch == '[') {
				deque.push(']');
			} else if (ch == '{') {
				deque.push('}');
			} else {

				if (deque.isEmpty()) {
					return false;
				}

				Character top = deque.pop();
				if (ch != top) {
					return false;
				}
			}

		}

		return deque.isEmpty();
	}

	private static boolean solution1(String str) {

		Stack<Character> stack = new Stack<>();

		for (char ch : str.toCharArray()) {

			if (ch == '(' || ch == '[' || ch == '{') {
				stack.push(ch);
			} else {
				if (stack.isEmpty()) {
					return stack.isEmpty();
				}

				char top = stack.pop();

				if (ch == ')' && top != '(') {
					return false;
				}

				if (ch == ']' && top != '[') {
					return false;
				}

				if (ch == '}' && top != '{') {
					return false;
				}

			}

		}

		return stack.isEmpty();
	}

	private static boolean solution(String str) {
		while (str.contains("()") || str.contains("[]") || str.contains("{}")) {
			str = str.replace("()", "");
			str = str.replace("[]", "");
			str = str.replace("{}", "");
		}
		return str.isEmpty();
	}
}
