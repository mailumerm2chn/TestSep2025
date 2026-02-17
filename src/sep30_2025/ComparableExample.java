package sep30_2025;

import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class CompanyEmployee implements Comparable<CompanyEmployee> {
	CompanyEmployee(int id, String name, String department) {
		this.id = id;
		this.name = name;
		this.department = department;
	}

	String name;
	int id;
	String department;

	@Override
	public int compareTo(CompanyEmployee other) {
		return this.department.compareTo(other.department);
	}

	public String toString() {
		return id + " " + name + " " + department;
	}
}

class CompanyEmployeeNameComparator implements Comparator<CompanyEmployee> {
	@Override
	public int compare(CompanyEmployee o1, CompanyEmployee o2) {
		// TODO Auto-generated method stub
		return o1.name.compareTo(o2.name);
	}
}

class CompanyEmployeeDepartmentComparator implements Comparator<CompanyEmployee> {
	@Override
	public int compare(CompanyEmployee o1, CompanyEmployee o2) {
		// TODO Auto-generated method stub
		return o1.department.compareTo(o2.department);
	}
}

public class ComparableExample {

	public static void main(String[] args) {
		CompanyEmployee CompanyEmployee0 = new CompanyEmployee(0, "H", "HR");
		CompanyEmployee CompanyEmployee = new CompanyEmployee(1, "A", "HR");
		CompanyEmployee CompanyEmployee1 = new CompanyEmployee(2, "B", "HR");
		CompanyEmployee CompanyEmployee2 = new CompanyEmployee(3, "C", "IT");
		CompanyEmployee CompanyEmployee3 = new CompanyEmployee(4, "D", "IT");
		CompanyEmployee CompanyEmployee4 = new CompanyEmployee(5, "F", "ACCOUNT");
		CompanyEmployee CompanyEmployee5 = new CompanyEmployee(6, "E", "ACCOUNT");
		CompanyEmployee CompanyEmployee6 = new CompanyEmployee(7, "G", "SALES");

		List<CompanyEmployee> CompanyEmployeeList = Arrays.asList(CompanyEmployee0, CompanyEmployee, CompanyEmployee1,
				CompanyEmployee2, CompanyEmployee3, CompanyEmployee4, CompanyEmployee5, CompanyEmployee6);

//		Collections.sort(CompanyEmployeeList);
//		Collections.sort(CompanyEmployeeList, new CompanyEmployeeDepartmentComparator());
		Collections.sort(CompanyEmployeeList, new CompanyEmployeeNameComparator());
		CompanyEmployeeList.forEach(System.out::println);
	}

}
