package Day_41;

import java.util.Scanner;

public class LoginSystem {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String setUser = "RohitJain";
		String setUserId ;
		String setPass = "123@rohit";

		System.out.println("Enter User Name");
		String userName = sc.next();
		try {
			System.out.println("Enter User ID before Password");
			String userId = sc.next();

			int uId = Integer.parseInt(userId);

		} catch (NumberFormatException e) {
			System.out.println("Please Enter valid UserId");
			e.printStackTrace();
		}

		System.out.println("Enter Password");
		String password = sc.next();

		if (setUser.equals(userName) && setPass.equals(password)) {
			System.out.println("Login Successfully...");
		} else {
			System.out.println("InValid Credentials...");
		}

	}

}
