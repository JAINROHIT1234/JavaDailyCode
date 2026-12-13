/*
 * Q6. Hash Collision Experiment
Create a class:
class Employee {
    int id;
    String name;
}


Requirements:
- Override hashCode() so every Employee returns 100.
- Override equals() using employee ID.
- Add three employees with different IDs.
- Add one employee with an existing ID.
- Print HashSet size.
Expected result: 3.

Interview concept: Can two unequal objects have the same hashCode? Demonstrate it practically.
 * */

package Day_53_Override_equals_hashCode;

public class Employee {

	String name;
	int empId;

	Employee(String name, int empId) {
		this.name = name;
		this.empId = empId;
	}

	public boolean equals(Object obj) {

		Employee e = (Employee) obj;

		return this.empId == e.empId;

	}

	public int hashCode() {

		return 100;

	}

}
