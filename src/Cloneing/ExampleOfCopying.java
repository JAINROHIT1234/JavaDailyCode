package Cloneing;

public class ExampleOfCopying implements Cloneable  {
	    String name;
	    int age;
	    String city;
	    
	    
	    public ExampleOfCopying(String name,int age,String city) {
			this.name=name;
			this.age=age;
			this.city=city;
		}
	    
	    
	    public ExampleOfCopying(ExampleOfCopying obj) {
	    	
	    	this.name = obj.name;
	    	this.age=obj.age;
	    	this.city=obj.city;
	    	
	    }
	
	    public static void main(String args[]) throws CloneNotSupportedException {
	    	ExampleOfCopying eoc = new ExampleOfCopying("Rohit",23,"Banglore");
	    	System.out.println(eoc.name);
	    	System.out.println(eoc.age);
	    	System.out.println(eoc.city);
	    	ExampleOfCopying copy = eoc ;
	    	//Reference copied , now both the reference point same object 
	    	System.out.println(copy==eoc);
	    	System.out.println(copy.name);
	    	System.out.println(copy.age);
	    	System.out.println(copy.city);
	    	
	    	//Use of clone() method and use marker interface 
 	    	
	    	ExampleOfCopying duplicate = (ExampleOfCopying) copy.clone();
	    	System.out.println(duplicate.name);
	    	System.out.println(duplicate.age);
	    	System.out.println(duplicate.city);
	    	
	    	ExampleOfCopying kopy = new ExampleOfCopying(eoc);
	    	//Now 2 different object is created but content is same but inside the different object 
	    	System.out.println(kopy==eoc);
	    	System.out.println(kopy.name);
	    	System.out.println(kopy.age);
	    	System.out.println(kopy.city);
	    	System.out.println(kopy.name.equals(copy.name));
//	    	System.out.println(kopy.age.equals(copy.age));
	    	System.out.println(kopy.city.equals(copy.city));
	    	kopy.name="amar";
  	        kopy.age=23;
	    	kopy.city="sagar";
	    	System.out.println(kopy.name);
	    	System.out.println(kopy.age);
	    	System.out.println(kopy.city);   	
	    	 	
	    }
	    
}


