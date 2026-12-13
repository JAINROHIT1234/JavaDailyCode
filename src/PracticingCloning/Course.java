package PracticingCloning;

public class Course implements Cloneable {
	
	String courseName;
	Instructor instr;
	
	public Course(String courseName, Instructor instr) {
		this.courseName=courseName;
		this.instr=instr;
		
	}
	
	public Object clone() throws CloneNotSupportedException{
		
		Course course = (Course) super.clone();
		
		course.instr= (Instructor) instr.clone();
		
		return course;
	}

}
