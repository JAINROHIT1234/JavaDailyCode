package Day_42_Exception_Handling;

import java.util.Scanner;

public class WithdrawMoney {

	double balance = 10000;

	public static void main() {

		Scanner sc = new Scanner(System.in);

		System.out.println("Enter withdrawl amount");

		double amount = sc.nextDouble();

		WithdrawMoney wm = new WithdrawMoney();

		try {

			wm.withdraw(amount);

		} catch (InsufficientBalance i) {

			i.printStackTrace();

			System.out.println("We apololigize for Inconvinience..");

		}

	}

	void withdraw(double amount) throws InsufficientBalance {

		if (amount <= 0) {

			throw new IllegalArgumentException("Please enter positive amount");

		} else if (amount > balance) {

			throw new InsufficientBalance("Insufficient Balance....");

		} else {

			balance = balance - amount;

			System.out.println("Withdrawal Successfull of Amount..." + amount);

		}

	}

}
