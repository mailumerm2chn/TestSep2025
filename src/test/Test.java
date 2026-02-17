package test;

import java.util.Comparator;
import java.util.List;

public class Test {

	public static String findLongestCommonSubstring(String[] strs) {
		if (strs == null || strs.length == 0)
			return "";

		// Find the shortest string to reduce search space
		String shortest = strs[0];
		for (String str : strs) {
			if (str.length() < shortest.length()) {
				shortest = str;
			}
		}

		int maxLen = shortest.length();

		// Try all substrings of the shortest string, starting from longest
		for (int len = maxLen; len > 0; len--) {
			for (int start = 0; start <= maxLen - len; start++) {
				String candidate = shortest.substring(start, start + len);
				boolean isCommon = true;

				for (String str : strs) {
					if (!str.contains(candidate)) {
						isCommon = false;
						break;
					}
				}

				if (isCommon) {
					return candidate; // Return the first longest match
				}
			}
		}

		return ""; // No common substring found
	}

	public static void main(String args[]) {

		String[] words = { "Mohammed, interspecies", "interstellar", "interstate" };
		System.out.println("Longest Common Substring: " + findLongestCommonSubstring(words));

		String[] noCommon = { "apple", "banana", "carrot", "flow", "flowing", "flown" };
		System.out.println("Longest Common Substring: " + findLongestCommonSubstring(noCommon));

		System.exit(0);
		System.out.println("Welcome back to java");

		System.out.println(System.getenv());
		String sentence = "Welcome back to java Mohammed from Capgemini";
		String[] sentenceArray = sentence.split("\\s+");

		String maximumLengthWorld = List.of(sentenceArray).stream().max(Comparator.comparingInt(String::length))
				.orElse(null);
		System.out.println(maximumLengthWorld);

	}

}
