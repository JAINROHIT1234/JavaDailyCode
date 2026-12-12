package Day_4_Local_Class_Variables_Scope;

public class Employee {

	
//Class variable	
String name="RohitJain";
int id=1901;
double salary=100000.00;


String setName(String naam) { //Local variable used within the method after method call it destroy 
	name=naam;
	return name;
	
} 


int setId(int newId) {   //Local variable used within the method after method call it destroy 
	id=newId;
	return id;
}

double setSalary(double newSalary) {  //Local variable used within the method after method call it destroy 
	salary=newSalary;
	return salary;
	
}

  void display() {
	System.out.println(name);
	System.out.println(id);
	System.out.println(salary);
	
}



public static void main(String arsg[]) {
	
	Employee e = new Employee();
	e.display();
	e.setName("RashiJain");
	e.setId(2010);
	e.setSalary(200000);
	e.display();
	
}
	
}
