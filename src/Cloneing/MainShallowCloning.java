package Cloneing;

public class MainShallowCloning {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Emploi rohit = new Emploi(123,"RohitJainSagar",10000.00);
		
		Emploi newRohit =  (Emploi)rohit.clone();
		
		System.out.println(rohit.id);
		System.out.println(rohit.name);
		System.out.println(rohit.salary);
		
		//after Cloning
		
		System.out.println(newRohit.id);
		System.out.println(newRohit.name);
		System.out.println(newRohit.salary);
		
		newRohit.name="RjBanglore";
		newRohit.salary=100000;
		
		System.out.println(newRohit.id);
		System.out.println(newRohit.name);
		System.out.println(newRohit.salary);
		

	}

}
