package test;

import java.util.Arrays;
import java.util.function.Consumer;

class MyGreeter {

	public void sayHello(Object name) {
		System.out.println("Hello, " + name + "!");
	}

	/*
	 * public String sayHello(String name) { return "Hello, " + name + "!"; }
	 */
}

public class ParticularObjectMethodReference {

	public static void main(String[] args) {
		// Instance method reference of a particular object
//		Consumer<Object> greeting = new MyGreeter()::sayHello;
		Consumer<Object> greeting = p -> new MyGreeter().sayHello(p);

		Arrays.asList("List1", "List2", 1).stream().forEach(l -> greeting.accept(l));
//		Arrays.asList("List1", "List2", 1).stream().forEach(p -> greeting.sa(p));
	}
}
