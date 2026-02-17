package test;

import java.util.Arrays;

class Sample {
	public static void staticMethod() {
		System.out.println("Welcome");
	}

	public static void staticMethod(String name) {
		System.out.println("Welcome " + name);
	}

	public static void staticMethod(Object name) {
		System.out.println("Welcome " + name);
	}

	public void staticMethod(int name) {
		System.out.println("Welcome " + name);
	}

	public void myStaticMethod(int name) {
		System.out.println("Welcome " + name);
	}
}

public class StaticMethodReferenceSample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Arrays.asList("List1", "List2", 1).stream().forEach(Sample::staticMethod);
//		OR
		Arrays.asList("List1", "List2", 1).stream().forEach(p -> Sample.staticMethod(p));
	}

}
