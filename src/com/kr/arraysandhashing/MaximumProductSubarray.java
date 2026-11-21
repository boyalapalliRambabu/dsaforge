package com.kr.arraysandhashing;

public class MaximumProductSubarray {

	public static void main(String[] args) {
		int[] nums = { -2, 3, -4 };
		// bruetforce
		int res = solution(nums);
		System.out.println(res);
//		optimal
		int res1 = solution1(nums);
		System.out.println(res1);
	}

	private static int solution(int[] nums) {
		int maxProd = Integer.MIN_VALUE;
		for (int i = 0; i < nums.length; i++) {
			int product = 1;
			for (int j = i; j < nums.length; j++) {
				product *= nums[j];
				maxProd = Math.max(maxProd, product);
			}
		}
		return maxProd;
	}

	private static int solution1(int[] nums) {

		int maxProduct = nums[0];
		int minProduct = nums[0];
		int result = nums[0];

		for (int i = 1; i < nums.length; i++) {

			int num = nums[i];

			if (num < 0) {
				int temp = maxProduct;
				maxProduct = minProduct;
				minProduct = temp;
			}

			maxProduct = Math.max(num, maxProduct * num);
			minProduct = Math.min(num, minProduct * num);

			result = Math.max(result, maxProduct);
		}

		return result;
	}

//	Complexity
//	- Time: \(O(n)\) – visit every element once.
//	- Space: \(O(1)\) – only three variables.
//	5. Real-world use cases
//	The algorithm is useful whenever we need to find a contiguous sequence whose combined multiplicative effect is highest.
//
//	Here are some examples.
//
//	1. Financial returns
//
//	Suppose daily investment multipliers are 1.05, 0.90, 1.10. We can calculate the best contiguous period's compounded return.
//
//	Related concept: compound returns and maximum product.
//	2. Reliability analysis
//
//	Multiplying success probabilities across consecutive independent components can estimate end-to-end success probability. Maximum product can help compare sequences when the sequence boundaries are fixed or chosen from a timeline.
//	3. Time-series analytics
//
//	Find a continuous period with the largest compounded growth or multiplicative change.
//
//	For backend banking systems, this is more of an algorithmic pattern than a commonly used direct production operation. For example, payment success rates and transaction growth factors are often multiplicative, but they may require additional constraints beyond this exact problem.
//	6. The most important learning: Why track minimum?
//	Consider this array:
//	int[] nums = {-2, 3, -4};
//
//	Watch how the negative product becomes positive.
//
//	-2
//
//	Negative
//
//	3
//
//	Negative product
//
//	-4
//
//	Positive product
//	\[
//	(-2)\times3\times(-4)=24
//	\]
//	24
//	The previous minimum product becomes the new maximum.
//
//	If you only track the maximum product, you can miss this answer.
//	7. Test your understanding
//	Try this example before looking at the answer.
//	int[] nums = {-2, 0, -1};
//
//	What is the maximum product?
//
//	2
//
//	1
//
//	0
//
//	-1
//
//	[Check answer]
//
//	Remember this DSA pattern:
//	- Maximum Subarray → Track maximum sum.
//	- Maximum Product Subarray → Track maximum and minimum product.
//	- The reason → Negative × Negative = Positive.
//	The key lesson is not memorizing the code. It is understanding why a value that is currently the worst can become the best later.
}
