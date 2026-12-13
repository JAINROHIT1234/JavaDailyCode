package Day_41;
import java.util.InputMismatchException;
import java.util.Scanner;
public class OnlineShopping {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	double walletBalance = 5000;
	while(true) 
	try {
	System.out.println("Enter Price Item");
	double itemPrice = sc.nextDouble();
	if(itemPrice<=0) {
		System.out.println("Invalid Price");
	}else if (itemPrice>walletBalance) {
		System.out.println("Insufficient Balance");
	}else {
		
		walletBalance = walletBalance - itemPrice;
		System.out.println("Updated walletBalance : " + walletBalance);
		
		if(walletBalance==0) {
			System.out.println("Zero Balance , Recharge Wallet");
			break;
		}
		
	}

	}catch(InputMismatchException e) {
//	     System.out.println("Price should ne Integer");
		System.out.println(e.getMessage());
		e.printStackTrace();
	     sc.next();
	}
	
	
	
	
	}

}
