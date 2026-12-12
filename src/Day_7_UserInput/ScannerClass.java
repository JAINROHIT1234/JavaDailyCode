package Day_7_UserInput;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter the Name Of User : ");

		while (!sc.hasNext()) {
			System.out.println("Enter Valid Name ");
			sc.next();
		}

		String name = sc.nextLine();

		System.out.println("Enter the Age");
		int age;
		while (!sc.hasNextInt()) {
			System.out.println("Please Enter age in Integer Form");
			sc.next();
		}

		age = sc.nextInt();

		System.out.println("Enter the Annual Salary : ");
		double salary;
		while (!sc.hasNextDouble()) {
			System.out.println("Enter salary in Valid Form");
			sc.next();
		}

		salary = sc.nextDouble();

		System.out.println(name);
		System.out.println(age);
		System.out.println(salary);
	}

}
