package interview;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AnagramListTobeGrouped {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String[] anagramList = { "Apple", "Alepp", "ppelA", "banana", "ananab" };
		Map<String, List<String>> anagramMap = new HashMap<>();

		for (int i = 0; i < anagramList.length; i++) {
			char[] anagramChars = anagramList[i].toCharArray();
			Arrays.sort(anagramChars);

			anagramMap.computeIfAbsent(new String(anagramChars), a -> new ArrayList<>()).add(anagramList[i]);
		}

		for (List<String> s : anagramMap.values()) {
			System.out.println(s);
		}
	}

}
