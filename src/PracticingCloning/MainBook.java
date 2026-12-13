package PracticingCloning;

public class MainBook {

	public static void main(String[] args) throws CloneNotSupportedException {
		//When we do not pass any args inside the Publisher constructor , it prints nulls 
		Book book = new Book("CyberSecurity",52638,"12/02/27",new Publisher("Mookmati","12-6-1885"));
		
		Book duplicateEntry = (Book) book.clone();
		
		System.out.println(book.bookName);
		
		
		System.out.println(duplicateEntry.publish.publisherName);
		System.out.println(duplicateEntry.publish.dateOfPublish);
		
		//Here we give values inside the Publisher variables 
		
		duplicateEntry.publish.publisherName="Writer Rohit ZenJi";
		duplicateEntry.publish.dateOfPublish="19-01-2003";
		
        
		//set values and prints desired values 
		
		System.out.println(duplicateEntry.publish.publisherName);
		System.out.println(duplicateEntry.publish.dateOfPublish);
		
		book.bookName="The secret Murderer";
		
		
		System.out.println(book.bookName);
		
	}
	

}
