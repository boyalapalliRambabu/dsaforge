package com.kr.twopointers;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicatesFromSortedArray {
	public static void main(String[] args) {
//		Input:  [1, 1, 2, 2, 3]
//		Output: 3
//		Modified array: [1, 2, 3, _, _]

		int arr[] = { 1, 1, 2, 2, 3 };
//		int ans = solution(arr);
//		System.out.println(ans);
//		optrimal
		int ans1 = solution1(arr);
		System.out.println(ans1);
	}

	private static int solution1(int[] arr) {
		if (arr.length == 0) {
			return 0;
		}
		int slow = 0;
		for (int fast = 1; fast < arr.length; fast++) {

			if (arr[slow] != arr[fast]) {
				slow++;
				arr[slow] = arr[fast];
			}
		}

		return slow + 1;
	}

	private static int solution(int[] arr) {

		Set<Integer> set = new HashSet<>();
		for (int val : arr) {
			set.add(val);
		}

		int index = 0;

		for (int num : set) {
			arr[index++] = num;
		}

		return index;
	}

}
