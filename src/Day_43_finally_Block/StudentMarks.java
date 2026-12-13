package Day_43_finally_Block;

import java.util.Scanner;

public class StudentMarks {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Marksof Students :");
		int marks = sc.nextInt();
		StudentMarks s = new StudentMarks();
		try {
			s.validateMarks(marks);
		} catch (RuntimeException e) {
			System.out.println("Only Below 100 marks Allowed to enter");
		}

	}

	void validateMarks(int marks) throws RuntimeException {

		if (marks > 100) {
			throw new IllegalArgumentException("Please enter valid marks");
		} else {
			System.out.println("Marks is : " + marks);
		}

	}

}
