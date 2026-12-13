package Cloneing;

public class Product implements Cloneable {
	
	String productName;
	double price;
	
	
   public Product(String productName,double price) {
	   this.productName=productName;
	   this.price=price;
	   
   }   
   
   public Object clone() throws CloneNotSupportedException {
	   
	   return super.clone();
	   
	   
   }
	

}
