package Day_53_Override_equals_hashCode;

import java.util.HashSet;

public class MainStudent {

	public static void main(String[] args) {
		
		Student s1 = new Student(101,"Rohit");
		Student s2 = new Student(102,"Aniket");
		Student s3 = new Student(103,"Piyush");
		Student s4 = new Student(101,"Rohit");
		Student s5 = new Student(101,"Rohit");
		
		HashSet<Student> student = new HashSet<>();
		student.add(s1);
		student.add(s2);
		student.add(s3);
		student.add(s4);
		
		System.out.println(student.size());
		
		System.out.println(s1.equals(s4));
		
		System.out.println("s1 ka HashCode : " + s1.hashCode() + "  s4 ka HashCode : " + s4.hashCode() );
		
		
		

	}

}
