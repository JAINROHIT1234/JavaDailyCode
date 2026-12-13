package Day_41;

public class ExceptionHandling {

	public static void main(String[] args) {
	
		ExceptionHandling eh = new ExceptionHandling();
		eh.doSomething();
	
	}
	
	public void doSomething() {
		System.out.println("ExceptionHandling.doSomething()");
		String name = null;
		int amount=100;
		
		try {
			
			//Risky code  --> code which may throw an Exception
			amount = amount/0;
		    System.out.println(name.length()); //NPE  --> not handled
		    System.out.println("AFter Length");		//Ignored	
		}
		catch(NullPointerException e){  //This can catch Exceptions object and its Child
			System.out.println("Name is Null...");
			e.printStackTrace();
		}
		
		catch(ArithmeticException e ) {  //This can catch Exceptions object and its Child
			
			System.out.println("amount can not be / by Zero");
			e.printStackTrace();
		}
         
		
		System.out.println("ExceptionHandling.doSomething().....end");
		
	}
	
	
}
