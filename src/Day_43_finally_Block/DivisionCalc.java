package Day_43_finally_Block;

import java.util.Scanner;

public class DivisionCalc {

	public static void main(String[] args) throws ArithmeticException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter First Digit ");
		int a = sc.nextInt();
		System.out.println("Enter Second Digit");
		int b = sc.nextInt();

		if (b == 0) {
            
			try {
			throw new ArithmeticException(" / by Zero ");
			}catch(Exception e) {
				System.out.println("Try other Number instead of Zero");
				e.printStackTrace();
			}

		} else {
			int c;

			c = a / b;
			System.out.println("Division : " + c);

		}

	}

}
