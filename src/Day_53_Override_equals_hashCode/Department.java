package Day_53_Override_equals_hashCode;

public class Department {

	String departName;
	int departId;

	Department(int departId, String departName) {

		this.departId = departId;
		this.departName = departName;

	}

};

class Employi {

	String name;
	int empId;
	Department depart;

	public Employi(String name, int empId, Department d) {
		this.name = name;
		this.empId = empId;
		this.depart = d;

	}

	public boolean equals(Object obj) {

		Employee e = (Employee) obj;

		return this.empId == e.empId;

	}

	public int hashCode() {

		int hash;
		hash = this.empId;
		return hash;

	}

}
