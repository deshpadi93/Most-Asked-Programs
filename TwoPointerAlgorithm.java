package com.work;

import java.util.Arrays;
import java.util.List;

public class TwoPointerAlgorithm {

	public static void main(String[] args) {

		// 1. Two Pointer Problem 1
		System.out.println("is string valid palindrome : " + isPalindrome("a"));
		// 2. Two Pointer Problem 2
		System.out.println(
				"Two Sum II – Input Array Is Sorted  : " + Arrays.toString(twoSumHashMap(new int[] { 2, 7, 11, 15 }, 18)));
	}

	public static boolean isPalindrome(String s) {
		if (s == null || s.length() == 0)
			return false;
		s = s.toLowerCase();
		int l = 0;
		int r = s.length() - 1;
		while (l < r) {
			if (s.charAt(l) != s.charAt(r)) {
				return false;
			}
			l++;
			r--;
		}
		return true;
	}

	public static int[] twoSum(int[] numbers, int target) {
		int l = 0;
		int r = numbers.length - 1;
		int[] arr = new int[2];
		while (l < r) {
			int sum = numbers[l] + numbers[r];
			if (sum == target) {
				return new int[] { l, r };
			} else if (sum < target) {
				l++;
			} else {
				r--;
			}
		}
		return new int[] {};
	}

	public static int[] twoSumHashMap(int[] numbers, int target) {
		List<Integer> ls = Arrays.stream(numbers).boxed().toList();
		for (int i = 0; i < numbers.length; i++) {
			int numToFind = target - numbers[i];
			if (ls.contains(numToFind)) {
				return new int[] { i, ls.indexOf(numToFind) };
			}
		}
		return new int[] {};
	}

}
