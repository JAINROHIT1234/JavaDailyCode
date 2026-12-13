package Day_54_LinkedHashSet;

import java.util.Set;
import java.util.TreeSet;

public class CompareToMethod {

	public static void main(String[] args) {
		
		Set<String> treeSet = new TreeSet<>();
		
		treeSet.add("BLR");
		treeSet.add("Zimbambey");//CompareTo Method --> return type(int)
		//zero --> same
		//-ve --> first one is smaller
		//+ve --> first one is large
		
		treeSet.add("Xiaomi");
		treeSet.add("DElhi");
		treeSet.add("Makronia");
		
		System.out.println(treeSet);
		

	}

}
