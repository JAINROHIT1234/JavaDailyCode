package ExceptionPractice;

import java.io.File;
import java.io.FileOutputStream;

public class TryWithResource {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String file = "thgiygt.xml";
		try (FileOutputStream fos1 = new FileOutputStream(new File(file))) {

			String name = null;

			System.out.println(name.charAt(0));

		} catch (Exception e) {
            System.out.println("Null Pointer Exception");
			e.printStackTrace();

		} finally {
             
			System.out.println("TryWithResource.main()...End");
			// Now from here we do need to close file

		}

	}

}
