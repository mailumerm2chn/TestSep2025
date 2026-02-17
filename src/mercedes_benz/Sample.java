package mercedes_benz;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.stream.Collectors;

public class Sample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] intArray = new int[10];
		int[] intArrayFromInitialization = new int[] { 10, 15, 8, 49, 25, 98, 98, 32, 15 };
		String[] str = new String[] { "one", "two", "one" };

		System.out.println(Arrays.stream(str).collect(Collectors.groupingBy(i -> i, Collectors.counting())));

		List<Integer> myList = new ArrayList<>();
		List<String> list = List.of("1");

		System.out.println(Arrays.stream(intArrayFromInitialization).boxed().toList());
		;
		System.out.println(Arrays.stream(intArrayFromInitialization).boxed().count());
		;
		System.out.println(Arrays.stream(intArrayFromInitialization).boxed().distinct().toList());

//		Arrays.stream(intArrayFromInitialization).boxed().filter(distin)

		System.out.println(Arrays.stream(intArrayFromInitialization).distinct().count());

		Map<Integer, Long> collect = Arrays.stream(intArrayFromInitialization).boxed()
				.collect(Collectors.groupingBy(i -> i, Collectors.counting()));

		System.out.println(collect);

		Map<String, ArrayList<Float>> stockOrders = new HashMap<String, ArrayList<Float>>();
		Set<Entry<String, ArrayList<Float>>> entrySet = stockOrders.entrySet();
		entrySet.
		stockOrders.keySet().contains("");
		stockOrders.values();

//		List<Integer> list = List.of(intArray);
//		List<Integer> list = Arrays.asList(12,13,14);
	}

}
