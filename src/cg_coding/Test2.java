package cg_coding;

import java.util.Scanner;

/*
Capgemini in its online written test have a coding question, wherein the students are given a string with multiple characters that are repeated consecutively. You’re supposed to reduce the size of this string using mathematical logic given as in the example below
 */
public class Test2 {

	public static void main(String[] args) {
		System.out.println("Please enter the input");
		String input = null;
		Scanner scanner = new Scanner(System.in);
		if (scanner.hasNext()) {
//			new Scanner(System.in).next();
			input = scanner.next();
		}
		System.out.println(input);
		System.out.println(new Test2().returnFilteredRepeatedWords(input));
		scanner.close();
	}

	String returnFilteredRepeatedWords(String str) {
		char[] charArray = str.toCharArray();
		char[] master = new char[str.length()];

		for (int i = 0; i < str.length(); i++) {

			for (int j = 0; j < master.length; j++) {

				if (master[i] == charArray[j]) {

				} else {
					master[i] = charArray[j];
				}

			}

		}
		return new String(master);
	}

	String returnFilteredRepeatedWordsUsingCharSequence() {

		return null;
	}
}
