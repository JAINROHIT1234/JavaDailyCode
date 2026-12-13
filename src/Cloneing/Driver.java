package Cloneing;

public class Driver {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		
		Address address = new Address("BTM","Stage 1","Banglore");
		
		Employee emp1 = new Employee("Rohit","1452emp",address);
		
		Employee clonedEmp2 = (Employee) emp1.clone();
		
		clonedEmp2.address.city="Hydrabad";
		
		System.out.println(emp1.address.city);
		
		System.out.println(clonedEmp2.address.city);
		
		
		

	}

}
