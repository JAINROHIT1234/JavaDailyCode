package Cloneing;

public class Emploi implements Cloneable {
	
	int id ;
	String name;
	double salary;
	
	public Emploi(int id , String name ,double salary) {
		this.id=id;
		this.name=name;
		this.salary=salary;
	}
	
	
	public Object clone() throws CloneNotSupportedException {
		
		return super.clone();
		
	}
	
	
	

}
