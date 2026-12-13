package Day_53_Override_equals_hashCode;

import java.util.HashSet;

public class MainDepartment {

	public static void main(String[] args) {
		
		Department d1 = new Department(001,"IT");
		Department d2 = new Department(002,"Designing");
		
		Employi e1 = new Employi("Rohit", 104,d1);
		Employi e2 = new Employi("Amar",105,d2);
		Employi e3 = new Employi("Rohan", 106,d1);
		Employi e4 = new Employi("Aakash",107,d2);
		Employi e5 = new Employi("Rohit", 104,d1);
		Employi e6 = new Employi("Amar",106,d2);
		
		HashSet<Employi> employees = new HashSet<>();
		employees.add(e1);
		employees.add(e2);
		employees.add(e3);
		employees.add(e4);
		employees.add(e5);
		employees.add(e6);
		
		System.out.println(employees.size());
		
		
		
		
	}

}
