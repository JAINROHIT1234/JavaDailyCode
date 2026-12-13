package Day_25_final_keyword;

public class Compare {

	public static void main(String[] args) {
		StringBuilder sb1= new StringBuilder("Rohit");
		StringBuilder sb2= new StringBuilder("Rohit");
		System.out.println(sb1.equals(sb2)); // because SB equal do not able to override the object class method 
        String str = sb1.toString();
        String str2 = sb2.toString();
        System.out.println(str.equals(str2));//Now string class equals method able to override object class override method
	}

}
