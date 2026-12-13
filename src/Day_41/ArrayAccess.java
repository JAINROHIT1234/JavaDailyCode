package Day_41;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArrayAccess {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		try {
			String students[] = { "Rohit", "Arush", "Abhay", "Vinay", "Piyush" };
			while (true) {
				System.out.println("Enter Index For Name");
				int i = sc.nextInt();
				if(i==-1) {
					System.out.println("Exit Loop");
					break;
				}
				try {
					System.out.println(students[i]);
				} catch (ArrayIndexOutOfBoundsException a) {
					System.out.println("Try to access Valid Index");
					a.getMessage();
					a.printStackTrace();
				}
			}
		} catch (InputMismatchException e) {

			System.out.println("Index should be in Integer :");
			e.getMessage();
			e.printStackTrace();

		}

	}

}
