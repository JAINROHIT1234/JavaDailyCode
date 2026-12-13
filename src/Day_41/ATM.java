package Day_41;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ATM {
	public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
		double balance = 10000;
		System.out.println("Enter Withdrawl Amount : ");
		try {
			double amount = sc.nextDouble();
			if(amount>balance) {
				System.out.println("Insufficient Balance");
			}else if(amount<=0) {
				System.out.println("Please Enter Amount In Positive Number :");
			}else {
		
				balance = balance - amount;
				
				System.out.println("Amount Deducted Successfully : " + amount);
				
				System.out.println("Updated Balance : " + balance);
				
			}
		}
		catch(InputMismatchException e) {
		    System.out.println("Amount should be in Number (No String,No Text)");
		}
		}
}