package test;

import java.util.Arrays;
import java.util.function.Consumer;

public class ArbitraryObjectMethodReference {

	public static void main(String[] args) {
		Arrays.asList("List1", "List2").stream().map(s -> s.toLowerCase()).forEach(System.out::println);
		Arrays.asList("List1", "List2").stream().map(String::toLowerCase).forEach(System.out::println);
	}
}
