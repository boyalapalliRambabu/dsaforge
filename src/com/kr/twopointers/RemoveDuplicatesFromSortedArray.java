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

	
	
//	Your optimal solution is correct! This is an important DSA problem because it introduces the Slow and Fast Pointers pattern.
//
//	You have already learned:
//	- Container With Most Water → Opposite-direction pointers.
//	- Valid Palindrome → Opposite-direction pointers.
//	- Remove Duplicates → Same-direction pointers.
//	Let's understand the core idea and why it works.
//	1. Understand the problem
//	Input:
//	int[] arr = {1, 1, 2, 2, 3};
//
//
//	Expected result:
//	Unique elements count = 3
//	Modified array = [1, 2, 3, _, _]
//
//
//	The important condition is that the array is already sorted.
//
//	That means duplicate elements are always next to each other.
//
//	For example:
//	[1, 1, 2, 2, 3]
//	     ↑  ↑
//	   duplicates
//
//
//	We can use this property to remove duplicates without using another collection.
//	2. Core idea: Slow and Fast Pointers
//	Your code:
//	int slow = 0;
//
//	for (int fast = 1; fast < arr.length; fast++) {
//
//	    if (arr[slow] != arr[fast]) {
//	        slow++;
//	        arr[slow] = arr[fast];
//	    }
//	}
//
//	return slow + 1;
//
//
//	Understand the responsibilities:
//	Pointer	Responsibility
//	slow	Points to the last unique element
//	fast	Searches for the next different element
//
//	Core logic:
//
//	When arr[slow] == arr[fast], the current element is a duplicate. Ignore it.
//
//	When arr[slow] != arr[fast], a new unique element is found.
//	1. Move slow one position forward.
//	2. Copy the new unique element into arr[slow].
//	This way, we overwrite duplicates in place.
//	3. Dry run with your input
//	Input:
//	int[] arr = {1, 1, 2, 2, 3};
//
//
//	Initial state:
//	Index:  0  1  2  3  4
//	Array: [1, 1, 2, 2, 3]
//	        S  F
//
//
//	S = slow, F = fast
//	Step	Slow	Fast	Comparison	Action
//	1	0	1	1 == 1	Ignore duplicate
//	2	0	2	1 != 2	slow++, arr[1] = 2
//	3	1	3	2 == 2	Ignore duplicate
//	4	1	4	2 != 3	slow++, arr[2] = 3
//
//	Final array:
//	Index:  0  1  2  3  4
//	Array: [1, 2, 3, 2, 3]
//
//
//	Unique element count = 3
//	Important: Only the first three elements are meaningful. The remaining elements do not need to be cleared.
//	4. Visualize how pointers move
//	Pointer movement
//	Initial array
//	1
//
//	0
//
//	S
//
//
//	1
//
//	1
//
//	F
//
//
//	2
//
//	2
//	 
//
//
//	2
//
//	3
//	 
//
//
//	3
//
//	4
//	 
//
//
//
//
//	After processing duplicates
//	1
//
//	0
//	 
//
//
//	2
//
//	1
//	 
//
//
//	3
//
//	2
//
//	S
//
//
//	2
//
//	3
//	 
//
//
//	3
//
//	4
//	 
//
//
//
//	The first three positions contain the unique sorted elements.
//	5. Why does this algorithm work?
//	Because the array is sorted.
//
//	Consider:
//	[1, 1, 1, 2, 2, 3, 3, 4]
//
//
//	All occurrences of a number are grouped together.
//
//	So comparing the current unique element with the fast pointer is sufficient to determine whether we have found a new value.
//
//	We don't need a HashSet.
//	6. Brute force vs optimal
//	Your brute-force implementation:
//	Set<Integer> set = new HashSet<>();
//
//	for (int val : arr) {
//	    set.add(val);
//	}
//
//
//	There is one important issue with this implementation.
//
//	HashSet does not guarantee sorted iteration order.
//
//	For example, it may not preserve the original sorted order. So your brute-force solution does not reliably guarantee the required sorted output.
//
//	You could use a TreeSet to preserve sorted order, but that would use additional memory.
//	Comparison	HashSet approach	Two pointers
//	Time	O(n) average	O(n)
//	Extra space	O(n)	O(1)
//	Modifies original array	Yes	Yes
//	Preserves sorted order	Not guaranteed	Yes
//
//	Your optimal approach is the preferred solution.
//	7. Real-world use cases
//	The exact interview problem is a simplified version of operations commonly used in data processing.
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
//	1. Database data cleaning
//
//	Removing repeated values from sorted records or processing unique keys in an ordered data stream.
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
//	2. Banking transaction processing
//
//	Processing sorted transaction identifiers and skipping consecutive duplicate identifiers. Real reconciliation must also consider transaction references, amounts and status.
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
//	3. Log processing
//
//	Removing consecutive repeated events from sorted log data before further analysis.
//
//
//
//	8. Interview pattern recognition
//	Remember this distinction:
//	Pattern	Pointer movement	Example
//	Opposite direction	One starts at beginning, one at end	Valid Palindrome
//	Opposite direction	Both move inward	Container With Most Water
//	Same direction	Fast searches, slow writes	Remove Duplicates
//	Same direction	Fast searches, slow tracks	Move Zeroes
//
//	Your main takeaway:
//
//	Fast pointer explores. Slow pointer maintains the position where the next valid element should be placed.
}
