package com.kr.arraysandhashing;

public class FindMinimumInRotatedSortedArray {
	public static void main(String[] args) {
		int[] arr = { 4, 5, 6, 7, 0, 1, 2 };

		int res = solution(arr);
		System.out.println(res);

		int res1 = solution1(arr);
		System.out.println(res1);
	}

	private static int solution1(int[] arr) {

		int low = 0, high = arr.length - 1;
		int ans = Integer.MAX_VALUE;
		while (low <= high) {
			int mid = low + (high - low) / 2;

			if (arr[low] <= arr[high]) {
				return Math.min(ans, arr[low]);
			}

			if (arr[low] <= arr[mid]) {
				ans = Math.min(ans, arr[low]);
				low = mid + 1;
			} else {
				ans = Math.min(ans, arr[mid]);
				high = mid - 1;
			}
		}

		return ans;
	}
	
	

	private static int solution(int[] arr) {
		int ans = Integer.MAX_VALUE;
		for (int val : arr) {
			if (val < ans) {
				ans = val;
			}
		}
		return ans;
	}
	
	
	
//	Find Minimum in Rotated Sorted Array
//	This problem teaches you an important DSA pattern: Binary Search on a rotated sorted array.
//
//	The core concept is not simply finding the minimum. It is learning how to eliminate half of an array without checking every element.
//
//	Let's understand it step by step.
//	1. What is the problem asking?
//	Suppose you have a sorted array:
//	{0, 1, 2, 4, 5, 6, 7}
//
//
//	Now imagine someone rotates it:
//	{4, 5, 6, 7, 0, 1, 2}
//
//
//	Your task is to find the minimum element.
//	Answer = 0
//	Notice something important:
//
//	The array is not completely sorted anymore, but it still contains two sorted portions.
//	Visual understanding
//	4
//
//	5
//
//	6
//
//	7
//
//	0
//
//	1
//
//	2
//
//
//	First sorted portionSecond sorted portion
//	The minimum is where the rotation creates the boundary: 7 → 0.
//	2. What is the core idea?
//	Your code uses two important observations.
//
//	Observation 1: If the current search range is completely sorted, its first element is the minimum.
//	if (arr[low] <= arr[high]) {
//	    return Math.min(ans, arr[low]);
//	}
//
//
//	For example:
//	{0, 1, 2}
//
//
//	Since the first element is smaller than the last element, this range is sorted.
//
//	Therefore, the minimum is arr[low].
//
//	Observation 2: Identify which half is sorted.
//	if (arr[low] <= arr[mid])
//
//
//	This means the left half is sorted.
//
//	For example:
//	{4, 5, 6, 7, 0, 1, 2}
//
//
//	If low = 0, high = 6:
//	- mid = 3
//	- arr[low] = 4
//	- arr[mid] = 7
//	Since 4 <= 7, the left half is sorted.
//
//	Its minimum is 4.
//
//	But we need to check the other half because the actual minimum may be there.
//
//	So:
//	ans = Math.min(ans, arr[low]);
//	low = mid + 1;
//
//
//	We save the minimum candidate and eliminate the sorted left half.
//
//	If the left half is not sorted, the minimum is in the left portion (including mid), so:
//	ans = Math.min(ans, arr[mid]);
//	high = mid - 1;
//
//
//	We save arr[mid] as a candidate and continue searching left.
//	3. Dry run of your binary search solution
//	Input:
//	int[] arr = {4, 5, 6, 7, 0, 1, 2};
//
//
//	Initial values:
//	low = 0;
//	high = 6;
//	ans = Integer.MAX_VALUE;
//
//
//	Iteration 1
//	Variable	Value
//	low	0
//	high	6
//	mid	3
//	arr[low]	4
//	arr[mid]	7
//	arr[high]	2
//
//	Check:
//	4 <= 2  // false
//	4 <= 7  // true
//
//
//	Left half is sorted.
//
//	Save 4, then move right:
//	ans = 4;
//	low = mid + 1; // 4
//
//
//	Iteration 2
//
//	Now the search range is:
//	{0, 1, 2}
//
//
//	Variable	Value
//	low	4
//	high	6
//	mid	5
//	arr[low]	0
//	arr[high]	2
//
//	Check:
//	arr[low] <= arr[high]
//	0 <= 2 // true
//
//
//	The remaining range is sorted.
//
//	Return:
//	Math.min(ans, arr[low]);
//
//	Math.min(4, 0) = 0;
//
//
//	Final answer = 0
//	4. Understanding your two solutions
//	You have implemented two approaches.
//	Approach	Time complexity	Space
//	solution() – Linear search	O(n)	O(1)
//	solution1() – Binary search	O(log n)	O(1)
//
//	Your linear solution:
//	for (int val : arr) {
//	    if (val < ans) {
//	        ans = val;
//	    }
//	}
//
//
//	Checks every element.
//
//	Your binary search solution eliminates approximately half of the search range in each iteration.
//
//	This is why binary search is more efficient for large arrays.
//	5. What are the real-world use cases?
//	Finding the minimum in a rotated array itself is a fairly specialized operation. But the underlying concept is useful in several systems.
//
//
//
//
//
//
//
//
//
//
//	1. Circular buffers and ring buffers
//
//	Data is stored in a fixed-size array and the logical starting position can move after wrapping around.
//
//	Binary search can help locate boundaries in a rotated, sorted representation, provided the data maintains the required ordering.
//
//
//
//
//
//
//
//
//
//
//
//
//
//	2. Distributed data and log processing
//
//	A sorted sequence may be shifted or partitioned. Understanding rotated ordering helps locate boundaries and minimum values efficiently.
//
//
//
//
//
//
//
//
//
//
//
//
//
//	3. Search in cyclically shifted datasets
//
//	Imagine a sorted dataset whose starting position changes. Instead of sorting everything again, binary search can exploit the existing order.
//
//
//
//	Where this becomes especially useful in backend development
//	For your Java/Spring Boot learning, the bigger benefit is the general binary search technique.
//
//	For example:
//	- Finding the first transaction with an amount above a threshold.
//	- Finding the first record after a particular timestamp in sorted data.
//	- Finding the smallest capacity that can handle a workload.
//	- Finding the first version where a bug appears.
//	These are related binary-search applications, although they are not all rotated-array problems.
//	6. Important: What should you learn from this problem?
//	Remember these three patterns:
//	Problem	Core learning
//	Binary Search	Eliminate half the search space
//	Find Minimum in Rotated Sorted Array	Identify the sorted half and search the other half
//	Search in Rotated Sorted Array	Identify the sorted half and decide which half can contain the target
//
//	Once you understand this problem, the next natural problem is Search in Rotated Sorted Array (LeetCode 33).
//
//	It uses almost the same logic, but instead of finding the minimum, you find a target.
//	7. Test your understanding
//	Suppose the array is:
//	{6, 7, 8, 1, 2, 3, 4, 5}
//
//
//	At the beginning:
//	low = 0;
//	high = 7;
//	mid = 3;
//
//
//	Which half is sorted?
//
//	Left half: 1

//	Right half: 5
//
//	Both halves
//
//	Check answer
//	My advice: Don't memorize the low, high, mid conditions. Understand why one half is sorted and how that helps you eliminate unnecessary elements. That is the real skill you are learning here.
}
