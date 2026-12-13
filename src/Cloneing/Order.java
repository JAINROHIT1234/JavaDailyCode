package Cloneing;

public class Order implements Cloneable{

	int orderId;
	Product product;
	int quantity;
	
	
	public Order(int orderId, Product product, int quantity) {
		super();
		this.orderId = orderId;
		this.product = product;
		this.quantity = quantity;
	}
	
	
	public Object clone() throws CloneNotSupportedException {
		return super.clone();
	}

}
