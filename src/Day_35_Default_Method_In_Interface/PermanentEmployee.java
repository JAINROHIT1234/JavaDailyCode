package Day_35_Default_Method_In_Interface;

public class PermanentEmployee implements IEmployeeBenefits{

	public void calculateBenefits(double salary) {
		
		double raise ;
		int rate = 10;
	
		raise = (salary*10/100);
		System.out.println("Raise of 10% in salary every year : " + raise);
		System.out.println("Total salary of emplyee Yearly :  " + (salary*12 + raise) );
        return ;
		
	};
	
	
	public void displayPolicy(){
		
		System.out.println("Work from Office");
		System.out.println("Salary Credited on 30th");
		
	}
	
	
	
}
