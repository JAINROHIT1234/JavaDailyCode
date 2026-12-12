package Day_6;

public class Divisibility {

	public static void main(String args[]) {
		
		int num = Integer.parseInt(args[0]);
		
		if(num%3==0 && num%5==0) {
			
			System.out.println(num + "The Number is divisible By 3 and 5" );
			
		}
		
		else {
			
			System.out.println("This number is not divisible by 3 and 5");
		}
		

	}

}
