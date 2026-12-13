package PracticingCloning;

public class Department implements Cloneable {
	
	String departmentName;
	
	public Department(String departmentName) {
		this.departmentName=departmentName;
	}
	
	public Object clone() throws CloneNotSupportedException{
		return super.clone();
	}

}
