package Day_42_Exception_Handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class SalaryCalculator {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			System.out.println("Enter Basic Salary");
			double salary = sc.nextDouble();
			if (salary <= 0) {
				System.out.println("Please Enter Valid Salary");
			} else {

				double HRA =  salary * 0.20;
				double DA =   salary * 0.10;
				double finalSalary = salary + HRA + DA;

				System.out.println("Total Salary of An EMployee is : " + finalSalary);

			}
		} catch (InputMismatchException i) {
			System.out.println("Salary should be in numeric value");
		}

	}

}
