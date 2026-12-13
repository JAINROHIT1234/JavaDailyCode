package Day_55_Override_compareTo;

public class Employee implements Comparable<Employee> {

	int empId;
	String name;
	double salary;

	Employee(int empId, String name, double salary) {
		this.empId = empId;
		this.name = name;
		this.salary = salary;
	}

	public int compareTo(Employee e){
          
		if(this.empId<e.empId) {
			return -1;
		}
		else if(this.empId>e.empId){
			return 1;  
		}else {
			return 0;
		}

		
	}

	public String toString() {

		return "EmployeeId : " + this.empId + "  EmployeeName : " + this.name + " \n ";

	}

}
