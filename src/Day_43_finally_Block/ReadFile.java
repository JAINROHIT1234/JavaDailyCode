package Day_43_finally_Block;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class ReadFile {

	public static void main(String[] args) {
		
		try {
			readFile();
		}catch(FileNotFoundException f) {
			System.out.println("File Not Found ");
		}

	}
   //This example is of Checked Exception , CE forces us to declare exception name which have probability to come
	//If we don't want to Handle program , we can throws and leave all responsibility of that exception for caller method
	
	static void readFile() throws FileNotFoundException {

		FileReader fr = new FileReader("Rj.audio");

	}

}
