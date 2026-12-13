package Day_40_Memory_Leak;

public class Driver {
	
	Address address;
	Employee emp1;
	Employee cloneEmp;
	
	

	public  void main(String[] args) throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		
		address = new Address("16th MAin","27th cross","BAnglore");
		emp1 = new Employee("Kodwala","kw132",address);
		cloneEmp = (Employee) emp1.clone();
		
		emp1.address.city="Hyd";
		
		System.out.println(emp1.address.city);
		System.out.println(cloneEmp.address.city);
		
		emp1=null;
		address=null;

	}

}

//ThreadDump
//How to set heap in JVM 
