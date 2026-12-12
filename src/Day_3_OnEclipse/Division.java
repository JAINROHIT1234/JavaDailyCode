
public class Division {

	public static void main(String[] args) {
		
		if(args.length>=2) {
		int first = Integer.parseInt(args[0]);
	    int second = Integer.parseInt(args[1]);
	    
	    System.out.println("The Division is : " + Division.division(first,second));
	    
		}
	    
	}
		
		
   static int division(int a , int b) {

	   return a/b;
	   
   }
   

}
