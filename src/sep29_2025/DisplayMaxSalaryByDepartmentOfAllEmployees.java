package sep29_2025;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

class Employee {
	Employee(int id, String name, long salary, String department) {
		this.id = id;
		this.name = name;
		this.salary = salary;
		this.department = department;
	};

	int id;
	String name;
	long salary;

	public long getSalary() {
		return salary;
	}

	public void setSalary(long salary) {
		this.salary = salary;
	}

	String department;

	public String getDepartment() {
		return department;
	}

	public void setDepartment(String department) {
		this.department = department;
	}

	public String toString() {
		return id + " " + name + " " + salary + " " + department;
	}
}

public class DisplayMaxSalaryByDepartmentOfAllEmployees {

	public static void main(String args[]) {

		Employee employee = new Employee(1, "A", 1000, "Account");
		Employee employee1 = new Employee(2, "B", 2000, "IT");
		Employee employee2 = new Employee(3, "C", 3000, "Account");
		Employee employee3 = new Employee(4, "D", 1000, "HR");
		Employee employee4 = new Employee(5, "E", 4000, "HR");
		Employee employee5 = new Employee(6, "F", 5000, "IT");
		List<Employee> employeeList = List.of(employee, employee1, employee2, employee3, employee4, employee5);

		getAndPringMaxSalaryByUsingJavaStreamApi(employeeList);
		System.exit(0);

		Map<String, List<Employee>> employeeMap = new HashMap<>();
		for (Employee e : employeeList) {
			List<Employee> employeeListSeggregated = new ArrayList<>();
			if (employeeMap.containsKey(e.department)) {
				employeeMap.get(e.department).add(e);
			} else {
				employeeListSeggregated.add(e);
				employeeMap.put(e.department, employeeListSeggregated);
			}
		}

		/*
		 * class TempComparator implements Comparator<Employee> {
		 * 
		 * @Override public int compare(Employee o1, Employee o2) { // TODO
		 * Auto-generated method stub return Long.compare(o2.salary, o1.salary); } }
		 */

		Map<String, Long> finalMaxSalaryMap = new HashMap<String, Long>();
		Map<String, Long> finalMinSalaryMap = new HashMap<String, Long>();
		for (String e : employeeMap.keySet()) {
			List<Employee> sortedList = employeeMap.get(e);
//			sortedList.sort(new TempComparator());
//			sortedList.sort((o1, o2) -> Long.compare(o2.salary, o1.salary));
			sortedList.sort(Comparator.comparingLong(Employee::getSalary).reversed());

			finalMinSalaryMap.put(e, sortedList.getLast().salary);
			finalMaxSalaryMap.put(e, sortedList.getFirst().salary);
		}

		System.out.println("employeeMap = " + employeeMap);
		System.out.println("finalMap = " + finalMaxSalaryMap);
		System.out.println("finalMap = " + finalMinSalaryMap);

		System.exit(0);

//		{1, new Employee(1, "A", 1000)};
		Map<String, String> temp = new HashMap<String, String>();
		temp.put("k1", "Value1");
		temp.put("k2", "Value2");
		temp.put("k3", "Value3");
		temp.put("k4", "Value4");
		temp.put("k5", "Value5");
		temp.put("k6", "Value6");

		for (String i : temp.keySet()) {
			System.out.println(temp.get(i));
		}

	}

	private static void getAndPringMaxSalaryByUsingJavaStreamApi(List<Employee> employeeList) {
		// TODO Auto-generated method stub
		Map<String, Optional<Employee>> optionalEmployeeByMaxSalary = employeeList.stream().collect(Collectors
				.groupingBy(e -> e.department, Collectors.maxBy(Comparator.comparingLong(Employee::getSalary))));
		optionalEmployeeByMaxSalary.forEach((k, v) -> System.out.println(k + " " + v));

		Map<String, Optional<Employee>> optionalEmployeeByMinSalary = employeeList.stream().collect(Collectors
				.groupingBy(e -> e.department, Collectors.minBy(Comparator.comparingLong(Employee::getSalary))));
		optionalEmployeeByMinSalary.forEach((k, v) -> System.out.println(k + " " + v));

	}

}
