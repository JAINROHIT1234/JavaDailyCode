/*
 * Q1. Student Database

Create a HashMap to store student roll numbers and names.

Requirements:
- Add 5 students.
- Retrieve a student's name using their roll number.
- Check whether roll number 105 exists.
- Remove one student.
- Print the total number of students.
 * */
package Day_56_Map_Intro;

import java.util.HashMap;


public class StudentDatabase {
	
	public static void main(String[] args) {
		
		HashMap<Integer,String> students = new HashMap<>();
		
		students.put(101,"Raheem");
		students.put(102,"Keshav");
		students.put(103,"Mahesh");
		students.put(104,"Santosh");
		students.put(105,"Hari");
		
		System.out.println(students.get(101));
		System.out.println(students.containsKey(105));
		System.out.println(students.containsValue("Rohit"));
		System.out.println(students.remove(101));
		System.out.println(students.size());
		
		System.out.println(students);
		
	}
	

}
