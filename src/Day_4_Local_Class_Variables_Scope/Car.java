package Day_4_Local_Class_Variables_Scope;

public class Car {
	
	    double discountedP(double price) {	
		int discount = 10;
		double  dis = price * 0.10;
		double discountedPrice = price - dis ;
	
		return discountedPrice;
	}

	public static void main(String[] args) {
		
		Car c = new Car();

		System.out.println("Total price after Discount : " + c.discountedP(900000));
		
		
	}

}
