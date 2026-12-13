package Day_43_finally_Block;
import java.util.Scanner;
public class AgeValidation {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Age :");
		int age = sc.nextInt();
		if(age>18) {
			System.out.println("Eligible of Vote");
		}else {
			try {
			throw new IllegalArgumentException("Not Eligible");
			}
			catch(IllegalArgumentException e) {
//				System.out.println("Above 18 Allowed...");
				e.printStackTrace();
			}
		}

	}

}
