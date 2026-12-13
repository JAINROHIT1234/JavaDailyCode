package Day_55_Override_compareTo;

public class Product implements Comparable<Product> {

	String productName;
	String productType;

	public Product(String productName, String productType) {
		super();
		this.productName = productName;
		this.productType = productType;
	}

	@Override
	public int compareTo(Product p) {

		System.out.println(" Comparing (new) : " + this.productName + " ,against existing " + p.productName);
		int result = this.productName.compareTo(p.productName);
		System.out.println(result);
		return p.productName.compareTo(this.productName);

	}

	public String toString() {

		return "Product Name : " + this.productName + "Product Type : " + this.productType + " \n ";

	}

}
