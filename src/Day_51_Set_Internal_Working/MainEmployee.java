package Day_51_Set_Internal_Working;

import java.util.HashSet;

public class MainEmployee {

	public static void main(String[] args) {
		
		Employee e1 = new Employee("Rohit","Rj4512","Sagar");
		Employee e2 = new Employee("Mohit","Mj4512","Bhopal");
		Employee e3 = new Employee("Shobhit","Sj9612","Indore");
		Employee e4 = new Employee("Rohit","Rj4512","Sagar");
		
		HashSet<Employee> employees = new HashSet<Employee>();
		
		employees.add(e1);
		employees.add(e2);
		employees.add(e3);
		employees.add(e4);
		
		System.out.println(e1.equals(e4));
		System.out.println(employees.size());
//		System.out.println(employees);
		
		System.out.println(e1.toString());
		System.out.println(e2.toString());
		System.out.println(e3.toString());
		
	}

}
