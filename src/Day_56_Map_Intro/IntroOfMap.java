package Day_56_Map_Intro;

import java.util.HashMap;
import java.util.Map;

public class IntroOfMap {

	public static void main(String[] args) {

		Map<String, String> cityCapitals = new HashMap<>();// --> default capacity (16)
		//Storing key(Unique value) and value(Might be duplicate
		cityCapitals.put("MP", "Bhopal");
		cityCapitals.put("UP", "Lucknow");
		cityCapitals.put("AP", "Truanantpuram");
		cityCapitals.put("GJ", "GandhiNagar");
		cityCapitals.put("KRT", "Banglore");
		//When we have same key but different values so second one override the value of first one 
		cityCapitals.put("UP", "newLucknow");
		
		System.out.println("MP".hashCode() + " " + "GJ".hashCode());

		System.out.println(cityCapitals);

	}

}
