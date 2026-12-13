package DeSerializing;
import Day_38_Marker_Interface.Employee;


import java.io.*;


public class Driver {

	public static void main(String[] args) throws IOException, ClassNotFoundException{
		
		FileInputStream fis = new FileInputStream("D:\\Kodewala\\Java\\Interface\\EmployeeData.txt");
		ObjectInputStream ois = new ObjectInputStream(fis);
		Employee empObj = (Employee) ois.readObject();
		System.out.println("De-Serialized msg : " + "Name : " + empObj.getName() + "Address :" + empObj.getAddress() + "passWord" + empObj.getPassword());

	}

}
