package Day_41;

import java.util.InputMismatchException;
import java.util.Scanner;

public class StudentRecord {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			while(true) {
			System.out.println("Enter student Marks outff 100");
			int marks = sc.nextInt();
			if (marks > 100 || marks <= 0) {
				System.out.println("Invalid Marks Entered");
			} else if (marks >= 90 && marks <= 100) {
				System.out.println("Grade-A");
			} else if (marks < 90 && marks >= 75) {
				System.out.println("Grade-B");
			} else if (marks < 75 && marks >= 60) {
				System.out.println("Grade-C");
			} else if (marks<60 && marks>0){
				System.out.println("Fail");
			}else {
				break;
			}
			}

		} catch (InputMismatchException i) {
			System.out.println("Marks Should be Integer And Between 0-100 ");
		}
	}

}
