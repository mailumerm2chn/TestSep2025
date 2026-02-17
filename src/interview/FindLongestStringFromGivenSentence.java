package interview;

import static java.util.Comparator.comparingInt;
import static java.util.List.of;

public class FindLongestStringFromGivenSentence {

	public static void main(String[] args) {

		String sentence = "My name is Mohammed";
		String[] sentenceWordsArray = sentence.split("\\s+");

		System.out.println(
				of(sentenceWordsArray).stream().max(comparingInt(String::length)).orElse(null));
	}

}
