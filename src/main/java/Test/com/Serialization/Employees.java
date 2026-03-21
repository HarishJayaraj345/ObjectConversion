package Test.com.Serialization;

import java.io.Serializable;

public class Employees implements Serializable {
	
	private static final long serialVersionUID = 1L;
	int emp_id;
	String name;
	double salary;
	String role;
	String loaction;
	
	public Employees(int emp_id, String name, double salary, String role, String loaction) {
		this.emp_id = emp_id;
		this.name = name;
		this.salary = salary;
		this.role = role;
		this.loaction = loaction;
	}

	public int getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}

	public String getLoaction() {
		return loaction;
	}

	public void setLoaction(String loaction) {
		this.loaction = loaction;
	}

	@Override
	public String toString() {
		return "Employees [emp_id=" + emp_id + ", name=" + name + ", salary=" + salary + ", role=" + role
				+ ", loaction=" + loaction + "]";
	}
	
	
	
	
	

}
