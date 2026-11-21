package com.kr.twopointers;

public class ContainerWithMostWater {
	public static void main(String[] args) {
		int[] height = { 1, 8, 6, 2, 5, 4, 8, 3, 7 };

//		bruteforce
		int ans = solution(height);
		System.out.println(ans);
		// optimal
		int ans1 = solution1(height);
		System.out.println(ans1);
	}

	private static int solution1(int[] height) {
		int maxArea = 0;
		int left = 0, right = height.length - 1;
		while (left < right) {
			int width = right - left;
			int minHeight = Math.min(height[left], height[right]);
			int area = width * minHeight;
			maxArea = Math.max(maxArea, area);

			if (height[left] < height[right]) {
				left++;
			} else {
				right--;
			}
		}
		return maxArea;
	}

	private static int solution(int[] height) {

		int maxArea = 0;
		for (int i = 0; i < height.length; i++) {
			for (int j = i + 1; j < height.length; j++) {
				int width = j - i;
				int minHeight = Math.min(height[i], height[j]);
				int area = width * minHeight;
				maxArea = Math.max(maxArea, area);
			}
		}

		return maxArea;
	}
}
