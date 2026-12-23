
package com.collections;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Anagrams {

	public static boolean isAnagram(String s1, String s2) {
		if (s1.length() != s2.length()) {
			return false;
		}
		char[] c = s1.toCharArray();
		char[] c1 = s2.toCharArray();
		Arrays.sort(c);
		Arrays.sort(c1);
		return Arrays.equals(c, c1);
	}

	public static void main(String[] args) {

		String[] s = { "eat", "tea", "tan", "ate", "nat", "bat" };

		List<List<String>> lists = new ArrayList<>();

		boolean[] a = new boolean[s.length];

		for (int i = 0; i < s.length; i++) {

			if (a[i]) {
				continue;
			}

			List<String> k = new ArrayList<>();

			k.add(s[i]);
			a[i] = true;

			for (int j = i + 1; j < s.length; j++) {

				if (!a[j] && isAnagram(s[i], s[j])) {

					k.add(s[j]);
					a[j] = true;
				}
			}

			lists.add(k);
		}

		System.out.println(lists);
	}
}
