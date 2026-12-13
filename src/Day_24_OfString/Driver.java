package Day_24_OfString;

public class Driver {
 public static void main(String args[]) {
	 
	 String r1 = "Rohit";
	 // compiler create it one for memory optimization
	 String s1 = r1 + " learning is from" + "Kodwala from Banglore";
	 
	  System.out.println(s1);
	  
	  String s2 = "Kodewala"; //scp
	   String s3 = "Academy"; //scp
	   
	   String s4 = s2 +s3 ; //heap
	   
	   System.out.println(s4);
	   
	   String s5 = "KodewalaAcademy"; //scp //false
	   
	   System.out.println(s4==s5);
	   
	  //intern() function is used to copy object which is present in heap  to SCP 
	   // When you call s4.intern(), the Java Virtual Machine (JVM) checks if an identical string already exists in the pool:
	   //• If it exists: It returns the reference to the existing pooled string.
	  // • If it does not exist: It adds the string to the pool and returns its new reference
	   
	  System.out.println(s5 == s4.intern());
	 
	 
 }
}
