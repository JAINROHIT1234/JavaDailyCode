package Day_9_Array;

import java.util.Scanner;

public class equalIgnoreCaseMethod {

	public static void main(String args[]) {
		Scanner sc = new Scanner(System.in);

		String students[] = new String[10];

		students[0] = "RohitJain";
		students[1] = "JatinSoni";
		students[2] = "RudranshPatel";
		students[3] = "AbhishekKumar";
		students[4] = "SalmanKhan";
		students[5] = "AmarBargidier";
		students[6] = "SiddharthanS";
		students[7] = "VaidbhavSurya";
		students[8] = "HarshTrivedi";
		students[9] = "MohanMess";

		System.out.println(students[0]);
		System.out.println(students[1]);
		System.out.println(students[2]);
		System.out.println(students[3]);
		System.out.println(students[4]);
		System.out.println(students[5]);
		System.out.println(students[6]);
		System.out.println(students[7]);
		System.out.println(students[8]);
		System.out.println(students[9]);
        
		System.out.println("Search student from the list");
		
		String searchStu;
		boolean found = false;
		searchStu = sc.nextLine();
        
		
		
		for (int i = 0; i < students.length; i++) {

			if (students[i].equalsIgnoreCase(searchStu)) {

				System.out.println("Student is in List : " + students[i]);
				found = true;

			}

		}
		if (!found) {

			System.out.println("Student not in List");

		}

		sc.close();

	}
}
