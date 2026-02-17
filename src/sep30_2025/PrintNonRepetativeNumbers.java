package sep30_2025;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

class PrintNonRepetativeNumbers {

	public static void main(String args[]) {

		List<Integer> numbers = List.of(1, 1, 2, 3, 4, 4);

//		Set<Integer> hashSet = Set.of(numbers);

//		numbers.stream().forEach(System.out::println);
//		Set<Integer> setOfuniqueValues = 
		numbers.stream().collect(Collectors.toSet()).forEach(System.out::println);

	}
}