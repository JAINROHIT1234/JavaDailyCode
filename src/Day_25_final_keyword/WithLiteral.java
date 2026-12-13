package Day_25_final_keyword;

public class WithLiteral {

	public static void main(String[] args) {
	       String work = "coding";
	       String task = new String("coding"); //equal() vs == 
	                                           // == compare reference and equals() compares contents   
	       task.intern();
	       
	       System.out.println(work.equals(task));
	}

}
