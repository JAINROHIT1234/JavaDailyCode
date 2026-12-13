package Day_38_Marker_Interface;

import java.io.IOException;

public class MainSerialization {

	public static void main(String[] args) throws IOException {
			
	 Employee emp1 = new Employee("RohitJain","emp1920",100000,"Btm layout,Banglore","123466 ");
	 
     Serialization serial = new Serialization();
	  
	 serial.serializeObj(emp1);
	 
	 
	}

}
