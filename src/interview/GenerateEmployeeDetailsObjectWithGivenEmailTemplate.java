package interview;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

class EmployeeDetails {
	EmployeeDetails(int id, String companyEmail) {
		this.id = id;
		this.companyEmail = companyEmail;
	}

	private int id;
	private String companyEmail;

	@Override
	public String toString() {
		return "EmployeeDetails [id=" + id + ", companyEmail=" + companyEmail + "]";
	}
}

class Employee {
	Employee(int id, String firstName, String lastName) {
		this.id = id;
		this.firstName = firstName;
		this.lastName = lastName;
	}

	private int id;
	private String firstName;
	private String lastName;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}
}

public class GenerateEmployeeDetailsObjectWithGivenEmailTemplate {

	public static void main(String[] args) {
		Employee employee = new Employee(1, "Mohammed", "Umer");
		Employee employee1 = new Employee(2, "Mohammed1", "Umer1");
		Employee employee2 = new Employee(3, "Mohammed2", "Umer2");

		List<Employee> employeeList = new ArrayList<>();
		employeeList.add(employee);
		employeeList.add(employee1);
		employeeList.add(employee2);

		System.out.println(employeeList.stream()
				.map(p -> new EmployeeDetails(p.getId(), p.getFirstName() + p.getLastName() + "@company.com"))
				.collect(Collectors.toList()));
	}

}
