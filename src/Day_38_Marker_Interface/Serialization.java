package Day_38_Marker_Interface;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

//Serialization : Process of Writing Object into byte Stream so that it can be transfered over network, store to database 

// or write to file system 

public class Serialization {
	
	  public void serializeObj(Employee emp) throws IOException {
		  
		  FileOutputStream fos = new FileOutputStream("EmployeeData.txt");
		  
		  
		  //Merging of the Stream --> Pehle fos ko file se connect karo then oos ko file se connect karo
		  
		  ObjectOutputStream oos = new ObjectOutputStream(fos);
		  
		  oos.writeObject(emp);
		  
		  System.out.println("Object Copied inside File Successfully !!!");
		  
		 
	  }
	
}
