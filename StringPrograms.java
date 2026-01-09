package com.work;

import java.util.HashMap;

public class StringPrograms {
	static int step = 1;

	public static void main(String[] args) {
		System.out.println(lengthOfLongestSubstring("abcabcbb"));
		String s = "the sky is blue";
		System.out.println("reverse of string : " + reverseWordInString(s));
//		System.out.println(s.substring(1));
//		System.out.println(s.substring(1, 2));
//		System.out.println(s.trim());
//		System.out.println(s.indexOf('c'));
	}

	public static String reverse(String str) {
		if (str.isEmpty())
			return str;
		return reverse(str.substring(1)) + str.charAt(0);
	}

	public static String reverse1(String str) {
		String reversed = "";
		for (int i = str.length() - 1; i > 0; i--) {
			reversed = reversed + str.charAt(i);
		}
		return reversed;
	}

	public static String reverse2(String str) {

		char[] arr = str.toCharArray();
		int l = 0, r = str.length() - 1;
		while (l < r) {
			char temp = arr[l];
			arr[l] = arr[r];
			arr[r] = temp;
			l++;
			r--;
		}
		String s = new String(arr);
		return s;
	}

	public static String reverseWordInString(String str) {
		String[] words = str.split("\\s+");
		StringBuilder sb = new StringBuilder();
		for (int i = words.length - 1; i >= 0; i--) {
			sb = sb.append(words[i]);
			if (i != 0)
				sb.append(" ");
		}
		return sb.toString();
	}

	public static int lengthOfLongestSubstring(String s) {
		int max = 0;
		int left = 0;// two pointer sliding window
		int right = 0;
		HashMap<Character, Integer> map = new HashMap<>();
		char[] chars = s.toCharArray();
		for (right = 0; right < chars.length; right++) {
			if (map.containsKey(chars[right])) {
				left = map.get(chars[right]) + 1;
			}else {
			map.put(chars[right], right);
			int currentSubstringLength = right - left+1;
			if (max < currentSubstringLength)
				max = currentSubstringLength;}
		}
		return max;
	}
}
