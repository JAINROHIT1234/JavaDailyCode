package Day_55_Override_compareTo;

import java.util.TreeSet;

public class MainEmployee {

	public static void main(String[] args) {
		Employee e1 = new Employee(105,"Shashank",85000);
		Employee e2 = new Employee(106,"Shubham",415000);
		Employee e3 = new Employee(107,"Rohan",55000);
		Employee e4 = new Employee(109,"Anshul",15000);
		Employee e5 = new Employee(115,"Shiv",65000);
		Employee e6 = new Employee(105,"Pradumn",75000);
		
	  TreeSet<Employee> employee = new TreeSet<>();
	  
	  employee.add(e1);
	  employee.add(e2);
	  employee.add(e3);
	  employee.add(e4);
	  employee.add(e6);
	  employee.add(e5);
	  
	  System.out.println(employee);
		
		
	}

}
