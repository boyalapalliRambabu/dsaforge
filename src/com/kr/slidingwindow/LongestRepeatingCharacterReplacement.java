package com.kr.slidingwindow;

public class LongestRepeatingCharacterReplacement {

	public static void main(String[] args) {
		String str = "AABABBA";
		int k = 1;
//		bruteforce
		int ans1 = bruteSolution(str, k);
		System.out.println(ans1);
//      optimal
		int res = solution(str, k);
		System.out.println(res);
	}

	private static int bruteSolution(String str, int k) {
		int maxLength = 0;

		for (int left = 0; left < str.length(); left++) {

			int maxFreq = 0;
			int freq[] = new int[26];

			for (int right = left; right < str.length(); right++) {

				char ch = str.charAt(right);
				freq[ch - 'A']++;

				maxFreq = Math.max(maxFreq, freq[ch - 'A']);

				int windowLength = right - left + 1;
				int replaceLength = windowLength - maxFreq;

				if (replaceLength <= k) {
					maxLength = Math.max(maxLength, windowLength);
				}

			}

		}

		return maxLength;
	}

	private static int solution(String str, int k) {
		int left = 0;
		int maxFreq = 0;
		int maxLenthg = 0;
		int freq[] = new int[26];
		for (int right = 0; right < str.length(); right++) {
			char ch = str.charAt(right);
			freq[ch - 'A']++;
			maxFreq = Math.max(maxFreq, freq[ch - 'A']);
			while ((right - left + 1) - maxFreq > k) {
				freq[str.charAt(left) - 'A']--;
				left++;
			}
			maxLenthg = Math.max(maxLenthg, right - left + 1);
		}
		return maxLenthg;
	}

}
