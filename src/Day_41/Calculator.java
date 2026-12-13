package Day_41;
import java.util.Scanner;
public class Calculator {

	public static void main(String[] args) {
	 Scanner sc = new Scanner(System.in);
	 System.out.println("Enter First No.");
	int a = sc.nextInt();
	System.out.println("Enter Second No.");
	int b = sc.nextInt();
	int c;
	
	try {
		c = a/b;
		System.out.println("Result : " + c);
	} catch (Exception e) {
		System.out.println("Please enter positive divisor and should Not be 0 ");	
	}
	
	System.out.println("Calculation Completed...");

}

}