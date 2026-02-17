package interview;

public class FindLongestPrefixInGivenArrayOfStrings {

	public static void main(String[] args) {

		String[] arrayOfString = { "flickering", "flicker", "flickered", "flow", "flowing", "flown", "start",
				"starting", "started", "mentingy", "mentingys", "mentinging" };

//		System.out.println(findLongestCommonSubstring2(arrayOfString));

		System.out.println(
				findLongestCommonSubstring1(new String[] {"MohammediUmer", "MohammedUmerMujahid", "MohammedUmerM"}));
//		System.out.println(
//				findLongestCommonSubstring1(new String[] { "Umerfloweri", "floweri", "flowering", "floweriering" }));

//		System.out.println("floweri".indexOf("Umerfloweri") - 2);

//		System.out.println("flowering".indexOf("Umerfloweri"));

		System.exit(0);

		System.out.println(
				findLongestCommonSubstring1(new String[] { "Umerfloweri", "floweri", "flowering", "floweriering" }));
//		System.out.println(findLongestCommonSubstring2(new String[]{ "flower", "flow", "flowing"}));

		System.exit(0);
//		List.of(arrayOfString).stream().forEach(p -> System.out.println(p));

		String firstString = arrayOfString[0];
		String maxLengthPrefix = firstString;
		for (int i = 0; i < arrayOfString.length; i++) {
			for (int j = 0; j < arrayOfString.length; j++) {
				if (arrayOfString[i].startsWith(arrayOfString[j])
						&& arrayOfString[i].length() > maxLengthPrefix.length()) {
					maxLengthPrefix = arrayOfString[i];
				}
			}
		}
		System.out.println(maxLengthPrefix);
	}

	// this logic will never work as it will take the first string and search for it
	// in all other strings and when not found it will strip the last characters.
	public static String findLongestCommonSubstring2(String[] strs) {
		if (strs == null || strs.length == 0)
			return "";

		String prefix = strs[0]; // Start with the first string

		for (int i = 1; i < strs.length; i++) {
			while (strs[i].indexOf(prefix) != 0) {
				// Reduce the prefix until it matches the start of strs[i]
				prefix = prefix.substring(0, prefix.length() - 1);
				if (prefix.isEmpty())
					return "";
			}
		}
		return prefix;
	}

	public static String findLongestCommonSubstring1(String[] strs) {
		if (strs == null || strs.length == 0)
			return "";

		String reference = strs[0];
		int maxLen = reference.length();

		for (int len = maxLen; len > 0; len--) {
			System.out.println("len = " + len);
			for (int start = 0; start <= maxLen - len; start++) {
//				System.out.println("start = " + start);
				String candidate = reference.substring(start, start + len);
				System.out.println(" start = " + start + " start + len = " + (start + len) + " reference = " + reference + " candidate = " + candidate);
				boolean isCommon = true;

				for (int i = 1; i < strs.length; i++) {
//					System.out.println("i = " + i + " !strs[" + i + "].contain( " + candidate + ") = "+ strs[i] + " !strs[i].contains(candidate) = " + !strs[i].contains(candidate));
					System.out.println("i = " + i + " , " + strs[i] + ".contain( " + candidate + ") = "
							+ !strs[i].contains(candidate));
					
					if (!strs[i].contains(candidate)) {
						isCommon = false;
						break;
					}
				}

				if (isCommon) {
					System.out.println("isCommon = " + isCommon);
					return candidate;
				}
			}
		}

		return "";
	}

	public static String findLongestCommonSubstring(String[] strs) {
		if (strs == null || strs.length == 0)
			return "";

		String reference = strs[0];
		int maxLen = reference.length();
		String longestCommon = "";

		for (int len = maxLen; len > 0; len--) {
			for (int start = 0; start <= maxLen - len; start++) {
				String candidate = reference.substring(start, start + len);
				boolean isCommon = true;

				for (int i = 1; i < strs.length; i++) {
					if (!strs[i].contains(candidate)) {
						isCommon = false;
						break;
					}
				}

				if (isCommon) {
					longestCommon = candidate;
					return longestCommon; // Return immediately on first longest match
				}
			}
		}

		return "No common substring found."; // Fallback message
	}
}
