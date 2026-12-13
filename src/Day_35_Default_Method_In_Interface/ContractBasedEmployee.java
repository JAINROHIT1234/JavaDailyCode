package Day_35_Default_Method_In_Interface;

public class ContractBasedEmployee implements IEmployeeBenefits{
	
	public void calculateBenefits(double salary) {
		
		if(salary >= 100000) {
			
			System.out.println("Bonus of 10,000 is added in your Salary :");
			System.out.println("Monthly salary : " + salary/12);
			salary = salary + 10000;
			System.out.println(salary);
			
		}

	}
	
	
	
	public void displayPolicy() {
		
		System.out.println("1.Fixed Duration of Project");
		System.out.println("2.Yearly Incentive for ContractBased employee");
		System.out.println("3.project review every Month");
		System.out.println("Should be Present in every Meeting");
		
		
	}

}
