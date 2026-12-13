package Cloneing;

public class MainEcommerceSystem {

	public static void main(String[] args) throws CloneNotSupportedException {
		
		Product p1 = new Product("Laptop",50000);
		
		Order o1 = new Order(1001,p1,2);
		
		Order o2 =  (Order) o1.clone();
		
		o2.orderId = 1002;
	   
		o2.quantity=5;
		
		o2.product.price=60000;
		
		o2.product.productName = "Iphone18";
		
		System.out.println(o1);
		System.out.println(o1.orderId);
		System.out.println(o1.product.price);
		System.out.println(o1.product.productName);

		System.out.println(o2);
		System.out.println(o2.orderId);
		System.out.println(o2.product.price);
		System.out.println(o2.product.productName);
		System.out.println(o2.quantity);
		
		

	}

}
