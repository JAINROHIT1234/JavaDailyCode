package Day_43_finally_Block;

import java.util.Scanner;

public class PasswordValidate {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter PassWord ");
		String password = sc.next();
		PasswordValidate pv = new PasswordValidate();
		try {
		pv.validatePass(password);
		}catch(IllegalArgumentException i) {
			i.printStackTrace();
			System.out.println("Set Strong Password");
		}
	}

	void validatePass(String pass) {
		int len = pass.length();

		if (len < 8) {
			throw new IllegalArgumentException("Password should be Atleast of 8 Character");
		}

		System.out.println("Login Successfully...!!!");

	}

}
