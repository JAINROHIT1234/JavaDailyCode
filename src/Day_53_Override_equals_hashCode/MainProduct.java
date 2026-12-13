package Day_53_Override_equals_hashCode;

import java.util.HashSet;

public class MainProduct {

	public static void main(String[] args) {
		
		ProductEquality p1 = new ProductEquality();
		ProductEquality p2 = new ProductEquality(1011,"MoongDal",98.00);
		ProductEquality p3 = new ProductEquality(1012,"ChanaDal",88.00);
		ProductEquality p4 = new ProductEquality(1013,"ToorDal",118.00);
		ProductEquality p5 = new ProductEquality(1011,"MoongDal",90.00);
		ProductEquality p6 = new ProductEquality(1011,"MoongDal",90.00);
		ProductEquality p7 = new ProductEquality(1014,"UradDal",100.00);
		
		HashSet<ProductEquality> products = new HashSet<>();
		products.add(p1);
		products.add(p2);
		products.add(p3);
		products.add(p4);
		products.add(p5);
		products.add(p6);
		products.add(p7);
		
		System.out.println(products.size());
		System.out.println(p5.equals(p6));
		System.out.println(p5==p6);
		System.out.println(p5.hashCode()+ "  " + p6.hashCode());
		
		

	}

}
