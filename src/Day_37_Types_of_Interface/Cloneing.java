package Day_37_Types_of_Interface;

public class Cloneing  implements Cloneable { // giving permission of copy the object of Cloneing class by the help of Clonable interface 
	
	String name;
	String address;
	int salary;
	
	public Cloneing(String name,String address,int salary) {
		this.name=name;
		this.address=address;
		this.salary=salary;	
		
	}
	
	
	
	
	
	public Object clone() throws CloneNotSupportedException {
		
		return super.clone(); 
		
	}
	
}
