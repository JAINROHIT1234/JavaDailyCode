package Day_53_Override_equals_hashCode;

import java.util.Objects;

public class Book {
	
	String isbn;
	String title;
	String author;
	
	public Book(String isbn, String title, String author) {
		super();
		this.isbn = isbn;
		this.title = title;
		this.author = author;
	}
	
	
	public boolean equals(Object b) {
		
		Book book = (Book) b;
		
		return this.isbn.equals(book.isbn);
		
		
	}
	
	public int hashCode() {
		
		return Objects.hashCode(isbn) + Objects.hashCode(title);
		
	}
	
}
