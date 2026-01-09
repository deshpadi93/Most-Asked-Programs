package com.work;

public class KadensAlgo_MaxSumSubArray {

	public static void main(String[] args) {

		int arr[] = new int[] { 1, 3, 5, 2, -5, 11, 13, -9, 0, 6, 22 };
		System.out.println("Max Sum SubArray : " + maxSubArray2(arr));
	}

	public static int maxSubArray(int[] nums) {
		int currentSum = 0;
		int maxSum = 0;
		for (int i = 0; i < nums.length; i++) {
			currentSum = currentSum + nums[i];
			if (currentSum > maxSum)
				maxSum = currentSum;
			if (currentSum < 0)
				currentSum = 0;
		}
		return maxSum;
	}

	public static int maxSubArray2(int[] nums) {
		int currentSum = 0;
		int maxSum = 0;
		for (int i = 0; i < nums.length; i++) {
			currentSum = Math.max(nums[i], currentSum + nums[i]);
			maxSum = Math.max(maxSum, currentSum);
		}
		return maxSum;
	}

}
