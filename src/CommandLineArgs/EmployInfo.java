package CommandLineArgs;

public class EmployInfo {

	public static void main(String[] args) {
		String name = args[0];
		int empId = Integer.parseInt(args[1]);
		String department = args[2];
		
		
		System.out.println(name);
		System.out.println(empId);
		System.out.println(department);
		

	}

}
