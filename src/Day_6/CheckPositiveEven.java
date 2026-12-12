package Day_6;

public class CheckPositiveEven {

	public static void main(String[] args) {
          
		int num = Integer.parseInt(args[0]);
		
		if(num>0 && num % 2 == 0) {
			System.out.println("Number is Positive and Even");
		}else {
			System.out.println("Please enter Valid Number");
		}

	}

}
