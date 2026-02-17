package interview;

import java.util.stream.IntStream;

public class Palindrome {

	public static void main(String[] args) {
		String inputString = "Go  oG ";
//		String inputString = "GooGle";
		String reversedString = new String(new StringBuffer(inputString.replaceAll("\\s+", "")).reverse());
		if (inputString.replaceAll("\\s+", "").equals(reversedString)) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Its not palindrome inputString = " + inputString + " + reversedString = "
					+ reversedString + " \n\n");
		}

//		new Palindrome().checkGivenStringIsPalindromeOrNotUsingManualLoop(inputString);
//		new Palindrome().checkGivenStringBooleanOrNot(inputString);
		new Palindrome().checkGivenStringBooleanOrNotUsingJavaStreams(inputString);
	}

	boolean checkGivenStringBooleanOrNotUsingJavaStreams(String inputString) {
		String str = inputString.replaceAll("\\s+", "");
		boolean isPalindrome = true;
		if (IntStream.range(0, str.length() / 2).allMatch(i -> str.charAt(i) == str.charAt(str.length() - 1 - i))) {
			System.out.println("-- Its palindrome");
		} else {
			System.out.println("-- Its not a palindrome");
		}
		return isPalindrome;
	}

	boolean checkGivenStringBooleanOrNot(String str) {
//		System.out.println("normalized string = " + str.replaceAll("\\s+", ""));
		char[] charArray = str.replaceAll("\\s+", "").toCharArray();
		char[] firstHalf = new char[charArray.length - 1];
		boolean palindrome = true;

		for (int i = 0, j = charArray.length - 1; i < charArray.length / 2; i++, j--) {
//			firstHalf[i] = charArray[i];
			if (charArray[i] != (charArray[j])) {
				palindrome = false;
				System.out.println("** Its not palindrome = " + new String(charArray));
				break;
			}
		}

		if (palindrome) {
			System.out.println("** Its palindrome = " + new String(charArray));
		}
		System.out.println("first half = " + new String(firstHalf) + " full string = " + str);
		return false;
	}

	void checkGivenStringIsPalindromeOrNotUsingManualLoop(String inputString) {

		char[] inputStringArray = inputString.toCharArray();
		char[] reversedStringArray = new char[inputString.length()];
		for (int i = inputString.length() - 1, j = 0; i >= 0; i--) {
			reversedStringArray[j++] = inputStringArray[i];
		}

		int length = inputStringArray.length;
		for (char c : inputStringArray) {
			reversedStringArray[--length] = c;
		}
		System.out.println(" Reversed String Array = " + new String(reversedStringArray));
//		List.of(inputStringArray).stream().forEach(p -> reversedStringArray[--length] = p);
		System.out.println(IntStream.range(0, inputStringArray.length)
				.mapToObj(p -> inputStringArray[inputStringArray.length - 1 - p])
				.collect(StringBuilder::new, StringBuilder::append, StringBuilder::append));

		if (inputString.equals(IntStream.range(0, inputStringArray.length)
				.mapToObj(p -> inputStringArray[inputStringArray.length - 1 - p])
				.collect(StringBuilder::new, StringBuilder::append, StringBuilder::append).toString())) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Its not palindrome");
		}
		System.exit(0);
		char[] charArray = IntStream.range(0, inputStringArray.length)
				.mapToObj(p -> inputStringArray[inputStringArray.length - 1 - p])
				.collect(StringBuilder::new, StringBuilder::append, StringBuilder::append).toString().toCharArray();
		System.out.println("Sorted array from the advance for loop using stream = " + new String(charArray));
//		for (int i = inputString.length() - 1, j = 0; i >= 0 && j < inputString.length(); i--, j++) {
//			reversedStringArray[j] = inputStringArray[i];
//		}
		System.out.println("\n" + new String(inputStringArray) + "  " + new String(reversedStringArray));

	}

}
