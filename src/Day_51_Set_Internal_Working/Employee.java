package Day_51_Set_Internal_Working;

public class Employee {

	String name;
	String empId;
	String city;

	public Employee(String n, String eId, String c) {
		this.name = n;
		this.empId = eId;
		this.city = c;
	}

	@Override
	public boolean equals(Object obj) {

		Employee e = (Employee) obj;
		boolean result = this.name.equals(e.name) & this.city.equals(e.city) & this.empId.equals(e.empId);
		return result;

	}

	@Override
	public int hashCode() {

		int hash = this.name.hashCode() + this.city.hashCode() + this.empId.hashCode();
		return hash;

	}

}
