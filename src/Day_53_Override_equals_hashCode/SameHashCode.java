package Day_53_Override_equals_hashCode;

import java.util.HashSet;

public class SameHashCode {

	public static void main(String[] args) {
		
		Employee e1 = new Employee("Rohit",101);
		Employee e2 = new Employee("Rahul",102);
		Employee e3 = new Employee("Saiyam",113);
		Employee e4 = new Employee("Kapil",145);
		Employee e5 = new Employee("Rohit",185);
		Employee e6 = new Employee("Rahul",160);
		Employee e7 = new Employee("Saiyam",133);
		Employee e8 = new Employee("Kapil",178);
		Employee e9 = new Employee("Rohit",196);
		Employee e10 = new Employee("Rahul",174);
		Employee e11 = new Employee("Saiyam",13);
		Employee e12 = new Employee("Kapil",11);
		
		HashSet<Employee> emp = new HashSet<>(64);
		
		emp.add(e1);
		emp.add(e2);
		emp.add(e3);
		emp.add(e4);
		emp.add(e5);
		emp.add(e6);
		emp.add(e7);
		emp.add(e8);
		emp.add(e9);
		emp.add(e10);
		emp.add(e11);
		emp.add(e12);
		
		System.out.println(emp.size());

	}

}
