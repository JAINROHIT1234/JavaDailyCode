package Day_42_Exception_Handling;

import java.util.Scanner;

public class SingleCatch {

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
		}catch(Exception e) {
			System.out.println("Exception Occured...");
			e.printStackTrace();
		}

	}

}
