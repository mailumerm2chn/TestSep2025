package sep30_2025;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Employee {
	int id;
	String name;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	String department;

	Employee(int id, String name, String department) {
		this.id = id;
		this.name = name;
		this.department = department;
	}

	public String getDepartment() {
		return department;
	}

	public String toString() {
		return id + " " + name + " " + department;
	}
}

class EComparator implements Comparator<Employee> {
	public int compare(Employee e1, Employee e2) {
		return e1.department.compareTo(e2.department);
	}
}

class ENComparator implements Comparator<Employee> {
	public int compare(Employee e1, Employee e2) {
		return e1.name.compareTo(e2.name);
	}
}

public class SortTheEmployeeBasedOnDepartment {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee employee0 = new Employee(0, "H", "HR");
		Employee employee = new Employee(1, "A", "HR");
		Employee employee1 = new Employee(2, "B", "HR");
		Employee employee2 = new Employee(3, "C", "IT");
		Employee employee3 = new Employee(4, "D", "IT");
		Employee employee4 = new Employee(5, "F", "ACCOUNT");
		Employee employee5 = new Employee(6, "E", "ACCOUNT");
		Employee employee6 = new Employee(7, "G", "SALES");

		List<Employee> employeeList = Arrays.asList(employee0, employee, employee1, employee2, employee3, employee4,
				employee5, employee6);
		sortEmployeesByName(employeeList);
		System.exit(0);
//		employeeList.sort(Comparator.comparing(Employee::getDepartment));
		Collections.sort(employeeList, new EComparator());
//		System.out.println(employeeList).
		employeeList.forEach(System.out::println);

		Map<String, List<Employee>> listOfEmployees = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment));
		listOfEmployees.forEach((k, v) -> System.out.println(k + " " + v));

		// Sort the emplyees of that department by name
		System.out.print("Sored employees of the department");
		Map<String, List<Employee>> listOfEmployeesSortedByEmployeeName = employeeList.stream()
				.collect(Collectors.groupingBy(Employee::getDepartment));
		for (Map.Entry<String, List<Employee>> es : listOfEmployeesSortedByEmployeeName.entrySet()) {
			es.getValue().sort(new ENComparator());
		}
		System.out.println(listOfEmployeesSortedByEmployeeName);
	}

	private static void sortEmployeesByName(List<Employee> employeeList) {
		Collections.sort(employeeList, (Employee e1, Employee e2) -> e1.name.compareTo(e2.name));
		for (Employee e : employeeList) {
			System.out.print(e);
		}
	}

}
