package com.kr.slidingwindow;

public class MinimumWindowSubstring {

	public static void main(String[] args) {
		String s = "ADOBECODEBANC";
		String t = "ABC";
//		bruteforce
		String ans = solution(s, t);
		System.out.println(ans);
	}

	private static String solution(String s, String t) {

		int minLen = Integer.MAX_VALUE;
		int startIndex = 0;

		for (int left = 0; left < s.length(); left++) {

			int freq[] = new int[128];
			for (char ch : t.toCharArray()) {
				freq[ch]++;
			}

			for (int right = left; right < s.length(); right++) {
				freq[s.charAt(right)]--;
				boolean valid = true;

				for (int i = 0; i < 128; i++) {
					if (freq[i] > 0) {
						valid = false;
						break;
					}
				}
				int window = right - left + 1;
				if (valid) {
					if (window < minLen) {
						minLen = window;
						startIndex = left;
					}
				}
			}
		}
		if (minLen == Integer.MAX_VALUE) {
			return "";
		}

		return s.substring(startIndex, startIndex + minLen);
	}
}
