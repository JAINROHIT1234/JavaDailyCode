package Day_38_Marker_Interface;

import java.io.Serializable;


public class Employee implements Serializable {
    

	private static final long serialVersionUID = 1L;
	private  String name;
	private String empId;
	private int salary;
	private String address;
	private transient String userPass; 
	
	public Employee(String name, String empId, int salary, String address , String userPass) {
		super();
		this.name = name;
		this.empId = empId;
		this.salary = salary;
		this.address = address;
		this.userPass = userPass;
	}
	
	public String getPassword() {
		return userPass;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmpId() {
		return empId;
	}

	public void setEmpId(String empId) {
		this.empId = empId;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
	
	
}
