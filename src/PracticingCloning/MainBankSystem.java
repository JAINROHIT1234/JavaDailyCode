package PracticingCloning;

public class MainBankSystem {

	public static void main(String[] args) throws CloneNotSupportedException {
		Nominee nom = new Nominee("Rohit",24);
		BankAccount customer1 = new BankAccount(96874512,"RjBang",700000,nom);
		BankAccount customer2 = (BankAccount)customer1.clone();
		
		System.out.println(customer1.nominee.name);
		System.out.println(customer1.holderName);
		System.out.println(customer1.nominee.age);
		System.out.println(customer1.accountNumber);
		System.out.println(customer1.balance);
		
		customer1.nominee.name="AmarKuswaha";
		//Both object nominee name target name field of Nominee class 
		System.out.println(customer1.nominee.name);
		System.out.println(customer2.nominee.name);
		System.out.println(customer2.holderName);
		System.out.println(customer2.nominee.age);
		System.out.println(customer2.accountNumber);
		System.out.println(customer2.balance);
		System.out.println(customer1.hashCode()==customer2.hashCode());
		
		
		
	}

}
