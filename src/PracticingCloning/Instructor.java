package PracticingCloning;

public class Instructor implements Cloneable {
	String instructor;
	Department department;
	
	public Instructor(String instructor,Department department) {
		this.instructor=instructor;
		this.department=department;
	}
	
	public Object clone() throws CloneNotSupportedException {
		
		Instructor instr = (Instructor) super.clone();
		
		instr.department=(Department) department.clone();
		
		return instr;
		
	}
	

}
