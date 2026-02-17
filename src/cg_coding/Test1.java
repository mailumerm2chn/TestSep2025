package cg_coding;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

/*
 You have write a function that accepts, a string which length is “len”, the string has some “#”, in it you have to move all the hashes to the front of the string and return the whole string back and print it.
 */
public class Test1 {

	String str = "#mohammed#umer#mujahid";

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Enter the hashed string");

		Scanner scanner = new Scanner(System.in);
		String inputString = null;
		if (scanner.hasNext()) {
			inputString = scanner.next();
		}
		System.out.println(inputString);

//		System.out.println(new Test1().returnStrippedString(inputString));
//		System.out.println(new Test1().simpleTransformaitonLogic(inputString));
		System.out.println(new Test1().simpleTransformaitonLogicUsingStringBuilder(inputString));
		scanner.close();
	}

	StringBuffer simpleTransformaitonLogicUsingStringBuffer(String str) {

		StringBuffer hashes = new StringBuffer();
		StringBuffer others = new StringBuffer();
		char[] inputArray = str.toCharArray();

		for (int i = 0; i < str.length(); i++) {
			if (inputArray[i] == '#') {
				hashes.append(inputArray[i]);
			} else {
				others.append(inputArray[i]);
			}
		}
		return hashes.append(others);
	}
	
	StringBuilder simpleTransformaitonLogicUsingStringBuilder(String str) {
		
		StringBuilder hashes = new StringBuilder();
		StringBuilder others = new StringBuilder();
		char[] inputArray = str.toCharArray();
		
		for (int i = 0; i < str.length(); i++) {
			if (inputArray[i] == '#') {
				hashes.append(inputArray[i]);
			} else {
				others.append(inputArray[i]);
			}
		}
		return hashes.append(others);
	}

	String simpleTransformaitonLogic(String str) {

		String hashes = new String();
		String others = new String();
		char[] inputArray = str.toCharArray();

		for (int i = 0; i < str.length(); i++) {
			if (inputArray[i] == '#') {
				hashes += inputArray[i];
			} else {
				others += inputArray[i];
			}
		}
		return hashes + others;
	}

	List<Character> convertStringToArrayListOfCharacters(String str) {
		List<Character> listOfCharacters = new ArrayList<Character>();
		char[] charArray = str.toCharArray();

		for (int i = 0; i < str.length(); i++) {
			listOfCharacters.add(charArray[i]);
		}

		return listOfCharacters;
	}

	String returnStrippedString(String str) {
		int count = 0;

//		System.out.println(convertStringToArrayListOfCharacters(str));

//		System.exit(0);
//		List<Character> listOfCharacters = IntStream.range(0, str.length()).mapToObj(str::charAt).collect(Collectors.toList()); // Not recommended approach
//		List<Character> listOfCharacters = str.chars().mapToObj(c -> (char) c).collect(Collectors.toList());
		List<Character> listOfCharacters = convertStringToArrayListOfCharacters(str);

		List<char[]> of = List.of(str.toCharArray());

		for (int i = 0; i < listOfCharacters.size(); i++) {
			if (listOfCharacters.get(i).equals('#')) {
				listOfCharacters.remove(i);
				count++;
//				strArray.
//				strArray[i].
			}
		}
		return "#".repeat(count) + listOfCharacters.stream().map(String::valueOf).collect(Collectors.joining()); // toString();
	}
}
