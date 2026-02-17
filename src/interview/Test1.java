package interview;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
Q2:Please write a program in to group similar characters as shown below,
input :
String arr[] = { "abcd", "java", "dcba", "ajav", "xyz", "epam", "pame", "aepm" };
Output:
[epam, pame, aepm] 
[java, ajav] 
[abcd, dcba] 
*/
public class Test1 {

	/*
	 * Algorithem:
	 * 
	 * 1. Take the input as string array 2. Run a for loop and pick each string and
	 * compare with other string and find its palindrome or not 3. If its palindrome
	 * then store that item into an arraylist 4. Remove that item from the main list
	 * once a set is identified as palindrom from the mail list 5. Run this loop
	 * recursively untill all the items in the string array are covered.
	 */

	public static void main(String array[]) {
		System.out.println("create group of strings which are palindrome in nature");

		String[] stringArray = { "abcd", "java", "dcba", "ajav", "xyz", "epam", "pame", "aepm" };
		String[] sortedArray = new String[stringArray.length];
		String[] resultArray = new String[stringArray.length];
		Map<String, List<String>> grouped = new HashMap<>();

		int l = 0;
		for (int i = 0; i < stringArray.length; i++) {
			char[] charArray = stringArray[i].toCharArray();
			Arrays.sort(charArray);
			sortedArray[i] = new String(charArray);
			int k=0;
//			String[] tempArray = new String[stringArray.length];
			String tempString = null;
			for (int j=0; j<sortedArray.length;j++) {
			if (sortedArray[i].equals(charArray)) {
//				tempArray[k++] = new String(stringArray[i]);
				tempString = new String(stringArray[i]);
			}
//			resultArray[l++] = tempArray;
			}
			resultArray[l++] = tempString;
//			System.out.println(charArray.toString());
//			System.out.println(stringArray[i]);
		}

		List.of(sortedArray).stream().forEach(System.out::println);
//		System.out.println("sorted array : " + sortedArray);

//		List.of(stringArray).stream().

	}
}
