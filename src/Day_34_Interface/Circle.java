package Day_34_Interface;

public class Circle implements IShape{
	
	public double calculateArea() {
	
		int radius = 8;
		double area = 3.14*radius*radius;
		return area;
		
	}

}
