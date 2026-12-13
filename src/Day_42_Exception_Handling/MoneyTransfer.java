package Day_42_Exception_Handling;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MoneyTransfer {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

		int accountA = 20000;
		int accountB = 10000;
		System.out.println("Account A Balance : " + accountA);
		System.out.println("Account B Balance : " + accountB);

		try {
           while(true) {
			System.out.println("Enter Amount for Transfering ");
			int amount = sc.nextInt();

			if (amount <= 0) {
				System.out.println("Invalid Amount");
			} else if (amount > accountA) {
				System.out.println("Insufficient Balance");
			} else {
				accountA = accountA - amount;
				accountB = accountB + amount;

				System.out.println("After Transaction Account A Balance : " + accountA);
				System.out.println("After Transaction Account B Balance : " + accountB);
                  
			}
			}
		} catch (InputMismatchException e) {
			System.out.println("Amount should be Integer");
		}

	}

}
