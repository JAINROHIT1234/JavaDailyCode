package Day_57_Revision_Of_Collection;

import java.util.HashMap;

public class TestingMethods {

	public static void main(String[] args) {

		HashMap<Byte, String> map = new HashMap<>();
		map.put((byte) 100, "Virat");
		map.put((byte) 110, "RohitS");
		map.put((byte) 111, "Abhishek");
		map.put((byte) 113, "Ishan");
		map.put((byte) 127, "Virat");

		System.out.println(map.containsKey(118));
		System.out.println(map.containsValue("MohitSharma"));
		System.out.println(map.containsValue("RohitS"));
		
        System.out.println(map.replace((byte)110,"RavindraJadeda"));
        System.out.println((map.get((byte)110)));
		// System.out.println(map);

	}

}
