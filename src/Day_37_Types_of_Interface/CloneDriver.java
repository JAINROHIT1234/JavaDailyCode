package Day_37_Types_of_Interface;

public class CloneDriver {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Cloneing clone = new Cloneing("RohitJain","BTM 1st Stage",80000);
		
		// Copying object of one class into other class is critical activity it's need permission so marker interface came in this use 
		
		if (clone instanceof Cloneable) {
			System.out.println("Allowed for making copy");
		}else {
			System.out.println("Not Allowed");
		}
		
		
		
		Cloneing copyOfClone = (Cloneing)clone.clone(); //Downcasting 
		
		System.out.println(copyOfClone.name);
		System.out.println(copyOfClone.address);
		System.out.println(copyOfClone.salary);

	}

}
