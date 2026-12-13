/*
 * Q2. Product Equality

Create a Product class:
int productId;
String productName;
double price;


Requirements:
- Two products are equal if both productId and productName are equal.
- Price should not participate in equality.
- Override both methods.
- Store five products in a HashSet.
- Display the final count.
Test this carefully:
Product p1 = new Product(101, "Laptop", 50000);
Product p2 = new Product(101, "Laptop", 55000);


Should these be considered equal?

 * */

package Day_53_Override_equals_hashCode;

import java.util.Objects;

public class ProductEquality {
      int productId ;
      String  productName;
      double price ;
      
      ProductEquality(){
      }
      
      ProductEquality(int productId,String productName,double price){
    	  
    	  this.productId=productId;
    	  this.productName=productName;
    	  this.price=price;

      }
      
     public  boolean equals(Object obj) {
    	  ProductEquality p = (ProductEquality) obj;
    	  boolean res = this.productName.equals(p.productName) && this.productId==p.productId;
    	  return res;
   	  
      }
     
     public int hashCode() {
    	 
    	 return Integer.hashCode(productId) + Objects.hash(productName);
    	 
    	 
     }

      
      
      
      
	
	
	
}
