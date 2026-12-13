package Cloneing;

public class MainCustomer {

	public static void main(String[] args) throws CloneNotSupportedException {
	
		AccountDetails account = new AccountDetails(5000);
		
		Customer cus = new Customer(1245,account);
		

		System.out.println(cus.account.balance);
		
		Customer cus2 = (Customer) cus.clone();
		
		System.out.println(cus2.account.balance);
		
		System.out.println(cus.account==cus2.account);
		
		cus.account.balance=9000;
		
		System.out.println(cus.account.balance);

	}

}
