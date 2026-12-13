package Day_34_Interface;

public class MainShape {
	
	public static void main(String args[]) {
		
		IShape shape = new Circle();
		System.out.println(shape.calculateArea());
		shape = new Rectangle();
		System.out.println(shape.calculateArea());
		
	}

}
