package Day_25_final_keyword;

public class QueryGenerator {

	public StringBuilder generateQuery(int salary, String empId ) {
		
		StringBuilder query = new StringBuilder("Select * from employee");//create StringBuilder object
		
		if(salary>0) {
			
			query.append("where salary" + salary); //modifying existing objects
			
			
		}
		else if(empId != null) {
			query.append("where empId" + empId);//modifying existing object
			
		}
		else {
			
			query.append(";");
		}
		
		return query;
	}
	
	
}
