package Day_35_Default_Method_In_Interface;

public interface IEmployeeBenefits {
	
	void calculateBenefits(double salary);
	
	default void displayPolicy() {
		
		
		
	};
	

}
