package com.kr.twopointers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ThreeSum {
	public static void main(String[] args) {
		int arr[] = { 2, -2, 0, 3, -3, 5 };
//		bruteforce
		List<List<Integer>> ans = solution(arr);
		System.out.println(ans);
//		Optimal 
		List<List<Integer>> ans1 = solution1(arr);
		System.out.println(ans1);

	}

//	O(nlogn)+O(n*n)=O(n²)
//	Time complexity: O(n²)
//	Auxiliary space complexity: O(1) for the two-pointer algorithm, excluding sorting implementation details and output storage.
	private static List<List<Integer>> solution1(int[] arr) {

		List<List<Integer>> list = new ArrayList<>();

		Arrays.sort(arr);

		for (int i = 0; i < arr.length; i++) {
			if (i > 0 && arr[i] == arr[i - 1]) {
				continue;
			}

			int left = i + 1, right = arr.length - 1;

			while (left < right) {
				int sum = arr[i] + arr[left] + arr[right];

				if (sum == 0) {
					List<Integer> ans = Arrays.asList(arr[i], arr[left], arr[right]);
					list.add(ans);
					left++;
					right--;
					while (left < right && arr[left] == arr[left - 1]) {
						left++;
					}

					while (left < right && arr[right] == arr[right + 1]) {
						right--;
					}
				} else if (sum < 0) {
					left++;
				} else {
					right--;
				}

			}

		}
		return list;
	}

//	Time complexity: O(n³)
//	Auxiliary space complexity: O(n), for storing unique triplets in the HashSet and temporary lists.
	private static List<List<Integer>> solution(int[] arr) {
		Set<List<Integer>> set = new HashSet<>();
		int n = arr.length;
		for (int i = 0; i < n; i++) {
			for (int j = i + 1; j < n; j++) {
				for (int k = j + 1; k < n; k++) {
					if (arr[i] + arr[j] + arr[k] == 0) {
						List<Integer> list = Arrays.asList(arr[i], arr[j], arr[k]);
						Collections.sort(list);
						set.add(list);
					}
				}
			}
		}
		return new ArrayList<>(set);
	}
}
