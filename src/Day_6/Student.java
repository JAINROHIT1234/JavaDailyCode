package Day_6;
/* Mine Approach
 * 
public class Student {

	String name;
	int rollNumber;
	int marks;
	
	public static String schoolName;
	Student(String name,int rollNumber,int marks){
		schoolName="Kodwala_Academy";
		this.name=name;
		this.rollNumber=rollNumber;
		this.marks=marks;
	}
	
	public void schoolDetails(Student stu) {
	  System.out.println(schoolName);
	  System.out.println(stu.name);
	  System.out.println(stu.rollNumber);
	  System.out.println(stu.marks);
	  
	}
	
	public static void main(String args[]) {
		Student s1 = new Student("Rohit",101,99);
		Student s2 = new Student("Jatin",102,95);
		Student s3 = new Student("Harsh",103,88);
		
		s1.schoolDetails(s1);
		s2.schoolDetails(s2);
		s3.schoolDetails(s3);
		
	}
	
} */

public class Student{
	
	String name;
	int rollNo;
	int marks;
	static String schoolName="JosephConvent";
	
	Student (String name,int rollNo,int marks){
		this.name=name;
		this.rollNo=rollNo;
		this.marks=marks;
	}
	
	
	void display() {
		System.out.println("SchoolName : " + Student.schoolName );
		System.out.println("Name : " + name);
		System.out.println("RollNo : " + rollNo);
		System.out.println("Marks : " + marks);		
	}
	
	public static void main(String args[]) {
		Student s1 = new Student("Rohit",101,98);
		Student s2 = new Student("Aman",102,99);
		Student s3 = new Student("Rohan",103,85);
		s1.display();
		s2.display();
		s3.display();
		
	}
	
	
}
