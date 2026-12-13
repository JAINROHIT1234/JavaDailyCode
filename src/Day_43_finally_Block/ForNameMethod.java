package Day_43_finally_Block;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class ForNameMethod {

	public static void main(String args[]) {

		String name;
		name = null; // NullPointerException
		System.out.println(name.length());

		String className = "Day_43_finally_Block.ForNameMethod";

		try {

			ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(""));
			Class.forName(className);// Loading the class into memory
			System.out.println("File Found");
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
