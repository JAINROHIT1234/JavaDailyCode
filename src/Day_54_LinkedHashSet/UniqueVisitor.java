/*
 * Q8. Unique Visitors Tracking

  Ek website par visitors ke IDs receive ho rahe hain:
  int[] visitors = {
    101, 105, 102, 101, 108, 105, 110
};

  Requirements:
- Unique visitors maintain karo.
- First-time visit ka order preserve karo.
- Total unique visitors count karo.
- Check karo ki visitor 108 pehle visit kar chuka hai ya nahi.
 * */
package Day_54_LinkedHashSet;

import java.util.LinkedHashSet;

public class UniqueVisitor {

	public static void main(String[] args) {
		
		LinkedHashSet<Integer> visitor = new LinkedHashSet<>();
		visitor.add(101);
		visitor.add(105);
		visitor.add(102);
		visitor.add(101);
		visitor.add(108);
		visitor.add(105);
		visitor.add(110);
		
		System.out.println(visitor);
		System.out.println(visitor.size());
		System.out.println(visitor.contains(108));
		
		
		

	}

}
