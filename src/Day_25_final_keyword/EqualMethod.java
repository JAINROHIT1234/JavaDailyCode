package Day_25_final_keyword;

public class EqualMethod {

	public static void main(String[] args) {
		StringBuilder str = new StringBuilder("Rohitjain");
		StringBuilder name = new StringBuilder("Rohitjain");
		
		System.out.println(str.equals(name));//its gives "false" because stringBuilder class inherit equal()
                         //method from object class and in object class the implementation of equal()  method is 
		                // they compare reference not the actual content inside the object they only compare address where the actual
		                // object is present
	}

}
