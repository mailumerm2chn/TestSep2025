package interview;

public class CoreJavaStrings {

	public static void main(String args[]) {
		String str = "Umer";
//		System.out.println(str.substring(1, 50));
		System.out.println(new CoreJavaStrings().findTheLongestPrefixInTheGivenStringArray());
	}

	String findTheLongestPrefixInTheGivenStringArray() {

		String[] items = { "MohiammiediUmer", "MohammedUmerMujahid", "MohammedUmerM" };

		String reference = items[0];
		int maxLength = reference.length();

		for (int i = maxLength; i > 0; i--) {

			for (int j = 0; j <= maxLength - i; j++) {

				String candidate = reference.substring(j, j + i);
				boolean isCommon = true;

				for (int k = 0; k < items.length; k++) {

					if (!items[k].contains(candidate)) {
						isCommon = false;
						break;
					}
				}

				if (isCommon) {
					return candidate;
				}

			}
		}
		return "No Candidate found";

	}
}
