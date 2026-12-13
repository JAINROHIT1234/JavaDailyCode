package Day_34_Interface;

public class Rectangle implements IShape {

	@Override
	public double calculateArea() {
		int length=9;
		double breadth=12;
		double area = length * breadth ;
		return area;
	}
	
	

}
