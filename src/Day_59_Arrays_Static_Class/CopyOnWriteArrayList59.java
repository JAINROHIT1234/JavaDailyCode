package Day_59_Arrays_Static_Class;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

//CopyOnWriteArrayList is collection which allow every type of object 
//if we want to store some specific type of data then it would be allow also that kind of . 

//It is fail safe , so it allow to add, remove , set while iterating 

/*
 * CopyOnWriteArrayList Java ke java.util.concurrent package ki ek thread-safe List implementation hai. Iska basic funda hai: "Jab bhi list mein koi change (write) karo, toh purane array ki ek nayi copy banao aur usme change karo."
Aapne pehle ConcurrentModificationException aur Iterator ke baare mein padha hai—CopyOnWriteArrayList isi exception se bachne ke liye banaya gaya hai.

1. Internal Working (Ye kaam kaise karta hai?)

Iske andar bhi ArrayList ki tarah ek normal Object[] array hota hai (jo volatile hota hai). Lekin iske read aur write operations bilkul alag tarike se kaam karte hain:
• Read Operations (get(), iterator()): Isme koi lock nahi lagta. Multiple threads ek hi samay par bina ruke list ko read kar sakte hain. Ye bahut fast hota hai.
• Write Operations (add(), set(), remove()):
	1. Jaise hi koi thread add() ya remove() call karta hai, ek ReentrantLock lag jata hai (taaki ek waqt par sirf ek hi thread write kar sake).
	2. Andar maujood array ki ek bilkul nayi copy (Arrays.copyOf) memory mein banti hai.
	3. Naya element us nayi copy mein add ya remove hota hai.
	4. Kaam pura hone ke baad, internal reference purane array ko chhod kar naye array ko point karne lagta hai, aur lock khul jata hai.
 * 
 * */
public class CopyOnWriteArrayList59 {

	public static void main(String[] args) {
		
		CopyOnWriteArrayList<String> cow = new CopyOnWriteArrayList<String>();
		
		cow.add("Rohit");
		cow.add("Muskan");
		cow.add("Shubhashree");
		
		System.out.println(cow);
		
		Iterator<String> itr = cow.iterator();
		
		while(itr.hasNext()) {
			
			String name = itr.next();
			
			cow.add("Kashmira");
			
			
		  	
		}

		System.out.println(cow);
		
	}

}
