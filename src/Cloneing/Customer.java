package Cloneing;

public class Customer  implements Cloneable{
	
	int customerId;
	AccountDetails account; 
	
   public Customer(int customerId, AccountDetails account) {
	   this.customerId=customerId;
	   this.account = account;
   }

   
   public Object clone() throws CloneNotSupportedException{
	   return super.clone();  
   }
}
