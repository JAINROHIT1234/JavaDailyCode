package Day_41;

import java.util.InputMismatchException;
import java.util.Scanner;

public class DiffrentOperation {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {

			System.out.println("Enter First Number");
			int a = sc.nextInt();
			System.out.println("Enter Second Number");
			int b = sc.nextInt();

			while (true) {

				System.out.println("1.Addition");
				System.out.println("2.Subtraction");
				System.out.println("3.Multiplication");
				System.out.println("4.Division");
				System.out.println("5.Exit");

				System.out.println("Enter Operation");
				int c = sc.nextInt();

				if (c == 5) {
					System.out.println("Exits");
					break;
				}

				try {
					int result;
					switch (c) {
					case 1:
						result = a + b;
						System.out.println(result);
						break;
					case 2:
						result = a - b;
						System.out.println(result);
						break;
					case 3:
						result = a * b;
						System.out.println(result);
						break;
					case 4:
						result = a / b;
						System.out.println(result);
						break;
					default:
						System.out.println("Thank You For Using Calculator");

					}
				} catch (ArithmeticException p) {
					System.out.println("Do not Divide by Zero");
				}

			}

		}

		catch (InputMismatchException e) {
			System.out.println("Please enter Valid Integer Input");
		}

		sc.close();

	}
}