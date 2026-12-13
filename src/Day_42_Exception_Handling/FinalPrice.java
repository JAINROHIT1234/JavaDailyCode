package Day_42_Exception_Handling;

public class FinalPrice {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		FinalPrice fp = new FinalPrice();
		System.out.println(fp.discountedP(10000, 10));

	}
	
	double discountedP(double price , double perc) {
		double finalP=0;
		try {
		finalP = price - price*perc/100;
		return finalP; //return value has been decided 
		}catch(Exception e) {
			System.out.println("Some erroe Occured...");
		}finally {
			finalP=11000;
			return finalP;//again returning value
		}
		
		
	}

}
