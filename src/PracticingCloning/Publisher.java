package PracticingCloning;

public class Publisher implements Cloneable {

	String publisherName;
	String dateOfPublish;
	
	
	public Publisher(String publisherName,String dateOfPublish) {
		this.publisherName=publisherName;
		this.dateOfPublish =dateOfPublish;
			
	}
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}
	
}
