package Day_43_finally_Block;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class CompileException {

	public static void main(String[] args) {
		
		try {
		fileReader();
		}catch(FileNotFoundException f) {
			System.out.println(f.getMessage());
			f.printStackTrace();
		}

	}
	
	public static void fileReader() throws FileNotFoundException {
		//We get to know about the exception in compile time like if you remove throws FileNotFoundException
		//you will get red lines
		FileReader fr = new FileReader("java.txt");
		
	}

}
