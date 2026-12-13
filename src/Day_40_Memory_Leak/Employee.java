package Day_40_Memory_Leak;

public class Employee implements Cloneable {
	
	String name;
	String empCode;
	Address address;
	
	
	public Employee(String name , String empCode , Address address) {
		super();
		this.name=name;
		this.empCode=empCode;
		this.address=address;

	}
	
	
	public Object clone() throws CloneNotSupportedException {
		
		return super.clone();
	}


}
