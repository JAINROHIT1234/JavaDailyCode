package Day_55_Override_compareTo;

import java.util.TreeSet;

public class MainStudent {

	public static void main(String[] args) {
		
		TreeSet<Student> students = new TreeSet<>();
		students.add(new Student(001,"Rohit",95));
		students.add(new Student(002,"Roshan",55));
		students.add(new Student(003,"Shivam",100));
		students.add(new Student(004,"Krishna",68));
		students.add(new Student(005,"Arihant",58));
		students.add(new Student(001,"Rohit",95));
		
		
		System.out.println(students);
		System.out.println(students.size());
		
				
	
	
	
	
	}

}
