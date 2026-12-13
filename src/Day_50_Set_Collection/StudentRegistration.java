package Day_50_Set_Collection;

import java.util.HashSet;
import java.util.Scanner;

public class StudentRegistration {

	public static void main(String[] args) {

//		HashSet<String> ids = new HashSet<>(Arrays.asList("Rj1452","Mv7485","Kl1425","Bj7412","PK7451","Mv7485"));
//		
//		System.out.println(ids);

		HashSet<String> ids = new HashSet<>();

		Scanner sc = new Scanner(System.in);

//		ids.add("Rj1452");
//		ids.add("Mv7485");
//		ids.add("Kl1425");
//		ids.add("Bj7412");
//		ids.add("PK7451");
//		ids.add("Mv7485");
		while (true) {
			System.out.println("Enter ID");

			String id = sc.next();

			if (ids.add(id)==false) {
                   
				System.out.println("User Already Exist !");
				System.out.println("Please Try Again");
				
//				ids.add(id);
//				System.out.println("User Registered Successfully ! ");
//				System.out.println(ids);

			} else {
//
//				System.out.println("User Already Exist !");
//				System.out.println("Please Try Again");
				System.out.println("User Registered Successfully ! ");
			    System.out.println(ids);
			    System.out.println(ids.size());
			}

		}

	}

}
