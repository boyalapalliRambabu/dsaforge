package com.kr.twopointers;

import java.util.Arrays;

public class MoveZeroes {

	public static void main(String[] args) {
//		Input:  [0, 1, 0, 3, 12]
//		Output: [1, 3, 12, 0, 0]

		int arr[] = { 0, 1, 0, 3, 12 };
//		int ans[] = solution(arr);
//		System.out.println(Arrays.toString(ans));
//		int ans1[] = solution1(arr);
//		System.out.println(Arrays.toString(ans1));
		int ans2[] = solution2(arr);
		System.out.println(Arrays.toString(ans2));
	}

	private static int[] solution2(int[] arr) {

		int slow = 0;
		for (int fast = 0; fast < arr.length; fast++) {
			if (arr[fast] != 0) {
				arr[slow] = arr[fast];
				slow++;
			}
		}
		while (slow < arr.length) {
			arr[slow++] = 0;
		}

		return arr;
	}

	private static int[] solution1(int[] arr) {
		int slow = 0;
		for (int fast = 0; fast < arr.length; fast++) {
			if (arr[fast] != 0) {
				int temp = arr[slow];
				arr[slow] = arr[fast];
				arr[fast] = temp;
				slow++;
			}
		}
		return arr;
	}

	private static int[] solution(int[] arr) {

		int temp[] = new int[arr.length];
		int index = 0;
		for (int num : arr) {
			if (num != 0) {
				temp[index++] = num;
			}
		}

		for (int i = 0; i < arr.length; i++) {
			arr[i] = temp[i];
		}

		return arr;
	}

	
//	[ ] 3Sum Closest
//	[ ] Trapping Rain Water
}
