package PracticingCloning;

public class Book implements Cloneable{
	
	String bookName;
	int bookId;
	String dateOfissue;
    Publisher publish;
	
	public Book(String bookName, int bookId, String dateOfissue, Publisher publish) {
		super();
		this.bookName = bookName;
		this.bookId = bookId;
		this.dateOfissue = dateOfissue;
		this.publish = publish;
	}
	
	
	public Object clone() throws CloneNotSupportedException {
		
		Book book = (Book) super.clone();
		book.publish = (Publisher) publish.clone();
		return book;
		
	}

}
