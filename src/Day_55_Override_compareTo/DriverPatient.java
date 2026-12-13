package Day_55_Override_compareTo;

import java.util.TreeSet;

public class DriverPatient {

	public static void main(String[] args) {
		
		PatientManagment p1 = new PatientManagment(901,"Asraf",3);
		PatientManagment p2 = new PatientManagment(909,"Usfaq",1);
		PatientManagment p3 = new PatientManagment(906,"Zaid",2);
		PatientManagment p4 = new PatientManagment(904,"Sulemaan",1);
		PatientManagment p5 = new PatientManagment(903,"Abdali",3);
		
		TreeSet<PatientManagment> patients = new TreeSet<PatientManagment>();
		
		 patients.add(p5);
		 patients.add(p4);
		 patients.add(p2);
		 patients.add(p3);
		 patients.add(p1);
		 
		 System.out.println(patients);
		 
		 
		 
		
		
		
		
	}

}
