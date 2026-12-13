/*
 * Q3. Book Management

Create a Book class:
String isbn;
String title;
String author;


Requirements:
- Two books are equal if their ISBN is the same.
- Override equals() and hashCode().
- Add duplicate books to a HashSet.
- Display only unique books.
Interview concept: Why is ISBN a better equality key than title?

 * */

package Day_53_Override_equals_hashCode;

import java.util.HashSet;
import java.util.Set;

public class BookManagment {
	
	public static void main(String[] args) {
		
		Book b1 = new Book("ISBN987","FairyTales","SexSphere");
		Book b2 = new Book("ISBN456","SecretMurder","AbhiinasMishra");
		Book b3 = new Book("ISBN123","DilKiAawaz","SanjayLila");
		Book b4 = new Book("ISBN789","MastRam","ChetanBhagat");
		Book b5 = new Book("ISBN987","FairyTalesPart2","SexSphere");
		
		Set<Book> books = new HashSet<>();
		books.add(b1);
		books.add(b2);
		books.add(b3);
		books.add(b4);
		books.add(b5);
		
		System.out.println(books.contains(b4));
		System.out.println(books.size());
		System.out.println(b1.equals(b5));
		System.out.println(b1.hashCode()+ " " + b5.hashCode());
	}
	
	

}
