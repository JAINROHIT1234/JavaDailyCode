package Day_59_Arrays_Static_Class;

import java.util.ArrayList;
import java.util.Iterator;

public class ConcurrentException {

	public static void main(String[] args) {

		ArrayList<String> list = new ArrayList<>();
		list.add("Rohit");
		list.add("Rohan");
		list.add("Rahul");
		list.add("Ravi");
		list.add("Ronit");
		list.add("Roshan");

		Iterator<String> itr = list.iterator();

		while (itr.hasNext()) {

			String element = itr.next();
           
			//Main thing is that Iterator inteface or we can iterator method  maintain modcount and expectedModCount if expectedMC is diffrent 
			//from actual modCount then it throw  ConcurrentModificationException 
			   
//             list.addLast("Rashi");
			// Got ConcurrentModificationException when we try to
			// add or remove element while iterating the list

			System.out.println(element);
			
			itr.remove();
			
			System.out.println(element);
			
			//Internally it maintain variable which are matching with each other 
			//modCount variable is matching with expected modCount so runs without exception 
			//But when actual modCount is different from expected modCount so give 
			//ConcurrentmodificationException
			//Only give when structural changes happen like add/remove not when we set 
			//because when we done set() operation  modCount remain same it replace the only not change number of elements 
			
			
			//Question : Interview question , what is Fail fast and Fail safe 
			
			//Fail fast :- Give Exception while iterating or when we try to change structure
			//
			//Fail safe :- 

		}

	}

}
