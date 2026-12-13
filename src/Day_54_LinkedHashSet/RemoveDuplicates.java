package Day_54_LinkedHashSet;

import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicates {

	public static void main(String[] args) {
		
		Set<String> names = new LinkedHashSet<>();
		names.add("jainWinRohit");
		names.add("MahakalKiDeewani");
		names.add("MrGopGop");
		names.add("SheruBhai");
		names.add("MrGopGop");
		names.add("MrGopGop");
		
		System.out.println(names);
		
		System.out.println(names.contains("jainWinRohit"));
		System.out.println(names.remove("MrGopGop"));
		System.out.println(names.isEmpty());
		System.out.println(names);
		System.out.println(names.removeAll(names));
		
		
		
	}

}
