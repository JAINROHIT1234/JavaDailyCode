package Day_25_final_keyword;

public class Stringbuilder {

	public static void main(String[] args) {
		StringBuilder sb = new StringBuilder("Kodewala");//First object in SCP
		// Second object  in heap because of new keyword 
		for(int i=0;i<10;i++) {
		sb.append("Academy"); // Third object in SCP because of string Literal
		}//only one modified object created (same object modified no new object create)
		System.out.println(sb);// Final modified object "Kodewala + Academy = KodewalaAcademy" in heap
		// So total object is 3

	}

}
