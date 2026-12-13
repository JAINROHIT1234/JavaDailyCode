package Day_23_String;

public class String_2 {
	
	public static void main(String args[]) {
		
		String s1 = "Kodwala"; //SCP -->13qwe
//		String s2 = new String ("Academy");// one object in scp + one in heap-->568hdg
		String s2 = new String (s1);
		System.out.println(s2);
		
		
//		System.out.println(s1==s2);   //  13qwe==568hdg
		
//		String s3 = new String("kodwala");
//		String s4 = new String ("kodwala");
		
//		System.out.println(s3==s4); //false  --> because it compare address and address are always assign different when new keyword use
		
//		System.out.println(s4.equals(s3)); //true --> because it compare content
		
		
		
		
	}

}
