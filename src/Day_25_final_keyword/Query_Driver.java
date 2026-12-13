package Day_25_final_keyword;

public class Query_Driver {

	public static void main(String[] args) {
		
		QueryGenerator genQuery = new QueryGenerator();
		
		StringBuilder result = genQuery.generateQuery(0,null);
		
		System.out.println(result);

	}

}
