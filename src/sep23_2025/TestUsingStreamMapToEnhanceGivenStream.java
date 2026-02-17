package sep23_2025;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

class Children {
	Children(String name) {
		this.name = name;
	}

	String name;

}

class Parent {
	List<Children> childres = new ArrayList<Children>();
}

public class TestUsingStreamMapToEnhanceGivenStream {

	public static void main(String[] args) {

		List<String> list = new ArrayList<>() {
			{
				add("a");
			}
		};
		List<List<String>> stringList = List.of(List.of("A", "B"), List.of("C", "D"));
		List<List<String>> stringList1 = List.of(Arrays.asList("A", "B"), List.of("C", "D"));
		List<List<String>> splittedStringList1 = List.of(Arrays.asList("A B", "C D"), List.of("E F", "G H"));
		List<Optional<String>> optionalString = List.of(Optional.of("O"), Optional.of("P"), Optional.empty());
		List<Integer> intList = List.of(1, 2, 3, 4, 5);

		Parent parent = new Parent();
		parent.childres.add(new Children("mohammed"));
		Parent parent1 = new Parent();
		parent1.childres.add(new Children("umer"));
		Parent parent2 = new Parent();
		parent2.childres.add(new Children("mujahid"));
		List<Parent> parentList = List.of(parent, parent1, parent2); // new Parent().childres.add(child1)

		System.out.println("stringList = " + stringList + ", stringList1 = " + stringList1);
		stringList.stream().flatMap(p -> p.stream()).collect(Collectors.toList()).forEach(System.out::println);
		splittedStringList1.stream().flatMap(p -> p.stream().flatMap(q -> Arrays.stream(q.split(" "))))
				.collect(Collectors.toList()).forEach(System.out::println);
		optionalString.stream().flatMap(s -> s.stream()).collect(Collectors.toList()).forEach(System.out::println);
		optionalString.stream().flatMap(Optional::stream).collect(Collectors.toList()).forEach(System.out::println);
		List<Integer> doubledAndTrippled = intList.stream().flatMap(p -> Stream.of(p * 2, p * 3))
				.collect(Collectors.toList());
		System.out.println(doubledAndTrippled);
		parentList.stream().flatMap(p -> p.childres.parallelStream()).collect(Collectors.toList())
				.forEach(p -> System.out.println(p.name));
		parentList.stream().flatMap(p -> p.childres.parallelStream()).limit(2).collect(Collectors.toList())
				.forEach(p -> System.out.println(p.name));
		;

		System.exit(0);
		List<List<String>> listOfList = new ArrayList<>();
		listOfList.add(new ArrayList<String>() {
			{
				add("One");
				add("Two");
			}
		});

		Map<Integer, String> map = new HashMap<>() {
			{
				put(1, "One");
				put(2, "One");
			}
		};
		map.forEach((k, v) -> System.out.println(k + "," + v));
		map.entrySet().forEach(System.out::println);
		map.values().forEach(System.out::println);
		map.keySet().forEach(System.out::println);
		map.values().stream().flatMap(f -> Arrays.stream(f.split("")));
		map.keySet().forEach(System.out::println);

		System.exit(0);

		String array11[] = { "Sam", "Adam", "Nicoloy", "Sam" };
		List<String> stringArray = Arrays.stream(array11).flatMap(f -> Arrays.stream(f.split("")))
				.collect(Collectors.toList());
		for (String s : stringArray) {
			System.out.println(s + "\n");
		}
		System.exit(0);

		String array10[] = { "Sam", "Adam", "Nicoloy", "Sam" };
		System.out.println(List.of(array10).stream().findFirst().orElse("Empty"));

		System.exit(0);
		String array9[] = { "Sam", "Adam", "Nicoloy", "Sam" };
		System.out.println(List.of(array9).stream().findAny().orElse("Empty"));

		System.exit(0);
		String array8[] = { "Sam", "Adam", "Nicoloy", "Sam" };
		List.of(array8).stream().filter(d -> !d.contains("a")).collect(Collectors.toList())
				.forEach(System.out::println);

		System.exit(0);

		String array7[] = { "Sam", "Adam", "Nicoloy", "Sam" };
		List.of(array7).stream().dropWhile(d -> d.contains("a")).collect(Collectors.toList())
				.forEach(System.out::println);

		System.exit(0);

		String array6[] = { "Sam", "Adam", "Nicoloy" };
		System.out.println(List.of(array6).stream().allMatch(p -> p.contains("a")));

		System.exit(0);

		String array5[] = { "Sam", "Adam", "Nicoloy" };
		System.out.println(List.of(array5).stream().anyMatch(p -> p.contains("a")));

		System.exit(0);

		String array4[] = { "Sam", "Adam", "Nicoloy", "Sam" };
		List.of(array4).stream().distinct().collect(Collectors.toList()).forEach(System.out::println);

		System.exit(0);

		String array3[] = { "Sam", "Adam", "Nicoloy" };
		System.out.println(List.of(array3).stream().count());

		System.exit(0);

		String array2[] = { "Sam", "Adam", "Nicoloy" };
		List.of(array2).stream().sequential().collect(Collectors.toList()).forEach(System.out::println);

		System.exit(0);

		String array1[] = { "Sam", "Adam", "Nicoloy" };
		List.of(array1).stream().sorted().collect(Collectors.toList()).forEach(System.out::println);

		String array[] = { "Sam", "Adam", "Nicoloy" };
		List.of(array).stream().map(i -> new Random().nextInt() + " - " + i).collect(Collectors.toList())
				.forEach(System.out::println);
		System.out.println("Test");

	}

}
