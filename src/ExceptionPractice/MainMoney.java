package ExceptionPractice;

public class MainMoney {

	public static void main(String[] args) {
		MoneyTransfer transfer = new MoneyTransfer();
		try {
		transfer.doPayment("Rohit",10000);
		}catch(FundTransferException f){
			System.out.println("Do not try to withDraw money More than Balance..");
			f.printStackTrace();
		}

	}

}
