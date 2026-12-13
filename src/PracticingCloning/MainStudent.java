package PracticingCloning;

public class MainStudent {

	public static void main(String[] args) throws CloneNotSupportedException {
		Department depart = new Department("Computer Science");
		Instructor instr = new Instructor("Anmol Mam",depart);
		Course course = new Course("Data Structure",instr);
		Students student = new Students("Rohit",24,course);
		
		Students stu2 = (Students)student.clone();
		
		System.out.println(student.course.instr.department.departmentName);
		
		stu2.course.instr.department.departmentName="Machanical";
		
		System.out.println(stu2.course.instr.department.departmentName);

	}

}
