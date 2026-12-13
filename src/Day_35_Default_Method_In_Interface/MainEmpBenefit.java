package Day_35_Default_Method_In_Interface;

public class MainEmpBenefit {
	
	public static void main(String args[]) {
		IEmployeeBenefits emp = new PermanentEmployee();
		emp.calculateBenefits(80000);
		emp.displayPolicy();
		emp=new ContractBasedEmployee();
		emp.calculateBenefits(500000);
		
	}

}
