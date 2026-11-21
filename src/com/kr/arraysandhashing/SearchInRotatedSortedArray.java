package com.kr.arraysandhashing;

public class SearchInRotatedSortedArray {

	public static void main(String[] args) {

		int arr[] = { 4, 5, 6, 7, 0, 1, 2 };
		int target = 0;
//		bruteforce
		int ans = solution(arr, target);
		System.out.println(ans);

//	    optimal
		int ans1 = solution1(arr, target);
		System.out.println(ans1);
	}

	private static int solution1(int[] arr, int target) {

		int low = 0, high = arr.length - 1;

		while (low <= high) {
			int mid = low + (high - low) / 2;

			if (arr[mid] == target) {
				return mid;
			}
			if (arr[low] <= arr[mid]) {
				if (target >= arr[low] && target < arr[mid]) {
					high = mid - 1;
				} else {
					low = mid + 1;
				}
			} else {
				if (target >= arr[mid] && target < arr[high]) {
					low = mid + 1;
				} else {
					high = mid - 1;
				}
			}
		}
		return -1;
	}

	private static int solution(int[] arr, int target) {
		for (int i = 0; i < arr.length; i++) {

			if (arr[i] == target) {
				return i;
			}
		}
		return -1;
	}

}
