 package com.kr.twopointers;

public class ValidPalindrome {

	public static void main(String[] args) {

		String str = "A man, a plan, a canal: Panama";
//		bruteforce
		boolean status = solution(str);
		System.out.println(status);
//		optimal
		boolean status1 = solution1(str);
		System.out.println(status1);
	}

	private static boolean solution1(String str) {

		int left = 0, right = str.length() - 1;
		while (left < right) {

			if (!Character.isLetterOrDigit(str.charAt(left))) {
				left++;
				continue;
			}

			if (!Character.isLetterOrDigit(str.charAt(right))) {
				right--;
				continue;
			}

			if (Character.toLowerCase(str.charAt(left)) != Character.toLowerCase(str.charAt(right))) {
				return false;
			}
			left++;
			right--;
		}

		return true; 
	}

	private static boolean solution(String str) {
		StringBuilder clean = new StringBuilder();
		for (char c : str.toCharArray()) {
			if (Character.isLetterOrDigit(c)) {
				clean.append(Character.toLowerCase(c));
			}
		}
		String origionl = clean.toString();
		String reverseStr = clean.reverse().toString();
		return origionl.equals(reverseStr);
	}

}
