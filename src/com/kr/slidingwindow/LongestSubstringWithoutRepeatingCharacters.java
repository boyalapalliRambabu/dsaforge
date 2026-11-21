package com.kr.slidingwindow;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class LongestSubstringWithoutRepeatingCharacters {

	public static void main(String[] args) {
		String str = "abcabcbb";
//		bruteforce
		int length = solution(str);
		System.out.println("Sub str length " + length);
//		betterApproach
		int betterApproachLength = betterApproach(str);
		System.out.println("Sub str better Approach Length " + betterApproachLength);
//		optimal
		int optimal = optimal(str);
		System.out.println("Sub str optimal Approach Length " + betterApproachLength);
	}

	private static int optimal(String str) {
		int left = 0;
		int maxlenth = 0;
		Map<Character, Integer> map = new HashMap<>();

		for (int right = 0; right < str.length(); right++) {

			char ch = str.charAt(right);

			if (map.containsKey(ch)) {
				left = Math.max(left, map.get(ch));
			}
			map.put(ch, right);
			maxlenth = Math.max(maxlenth, right - left + 1);
		}
		return maxlenth;
	}

	// Complexity:
//		- TC: O(n) average — each character enters and leaves the set at most once.
//		- SC: O(min(n, character set size)).
	private static int betterApproach(String str) {
		int left = 0;
		int maxLength = 0;
		Set<Character> set = new HashSet<>();
		for (int right = 0; right < str.length(); right++) {

			char ch = str.charAt(right);
			while (set.contains(ch)) {
				set.remove(str.charAt(left));
				left++;
			}
			set.add(ch);
			maxLength = Math.max(maxLength, right - left + 1);
		}
		return maxLength;
	}

//	Complexity:
//		- TC: O(n²) average.
//		- SC: O(min(n, character set size)) for the temporary HashSet.
	private static int solution(String str) {

		int maxlenth = 0;
		for (int i = 0; i < str.length(); i++) {
			Set<Character> set = new HashSet<>();
			for (int j = i; j < str.length(); j++) {
				char ch = str.charAt(j);
				if (set.contains(ch)) {
					break;
				}
				set.add(ch);
				maxlenth = Math.max(maxlenth, j - i + 1);
			}
		}
		return maxlenth;
	}

}
