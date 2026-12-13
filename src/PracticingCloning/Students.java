package PracticingCloning;

//University Management System 

public class Students implements Cloneable {
	
	String name;
	int age;
	Course course;
	
	public Students(String name,int age,Course course) {
		this.name=name;
		this.age=age;
		this.course=course;
		
	}
	
	public Object clone() throws CloneNotSupportedException {
		
		Students stu = (Students) super.clone();
		
		stu.course = (Course) course.clone();
		
		return stu;
		
		
	}
	

}
