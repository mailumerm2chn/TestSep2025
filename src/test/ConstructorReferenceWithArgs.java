package test;

import java.util.function.Function;

class Employee {
	String name;

	public Employee(String name) {
		this.name = name;
	}

	void getMyName() {

	}

	String putMyName() {
		return "";
	}
}

public class ConstructorReferenceWithArgs {
	public static void main(String[] args) {
		// Constructor reference with one argument
		Function<String, Employee> employeeCreator = Employee::new;

		Employee emp = employeeCreator.apply("Mujahid");
		System.out.println("Employee name: " + emp.name);
	}
}
