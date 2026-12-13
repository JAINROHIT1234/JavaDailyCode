package Day_42_Exception_Handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MultipleException {

	public static void main(String[] args) {

		Scanner s = new Scanner(System.in);
		int numbers[] = { 500, 650, 452, 785, 968 };
		try {
			while (true) {
				System.out.println("Enter Numbers for accessing elements : ");
				int n = s.nextInt();
				System.out.println(numbers[n]);
				System.out.println("Division digit");
				int d = s.nextInt();
				int result = numbers[n] / d;
				System.out.println(result);
			}
		} catch (ArrayIndexOutOfBoundsException a) {
			System.out.println("Please enter Valid Index ");
			a.printStackTrace();
		}  catch (InputMismatchException e) {
			System.out.println("Index should not be String or Other Letters");
			e.printStackTrace();
		} catch(ArithmeticException z) {
			System.out.println("d cannot be Zero or Negative");
			z.printStackTrace();
		}

	}

}
