package Day_55_Override_compareTo;

public class PatientManagment implements Comparable {

	int patientId;
	String name;
	int priority;

	public PatientManagment(int patientId, String name, int priority) {
		this.patientId = patientId;
		this.name = name;
		this.priority = priority;

	}

	public String toString() {

		return "Patient Id : " + this.patientId + "\n" + "Name : " + this.name + "\n" + "Priority : " + priority + "\n";

	}

	@Override
	public int compareTo(Object o) {

		PatientManagment p = (PatientManagment) o;

		int pPriority = Integer.compare(this.priority, p.priority);

		if (pPriority != 0) {

			return Integer.compare(this.priority, p.priority);

		}

		return Integer.compare(this.patientId, p.patientId);

	}

}
