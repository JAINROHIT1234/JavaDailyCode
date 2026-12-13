package Day_55_Override_compareTo;

public class Student implements Comparable<Student>{
	
	int stuId;
	String name;
	double percentage ;
	
	Student(int stuId , String name, double percentage){
		
		this.stuId=stuId;
		this.name=name;
		this.percentage=percentage;
		
	}

	@Override
	public int compareTo(Student o) {
		
		
		return (this.percentage<o.percentage) ? -1 : (this.percentage==o.percentage)? 0 : 1 ;
		
	}
	
	public String toString() {
		
		return "Name : " + this.name + "StuId : " + this.stuId + "Percentage : " + this.percentage + "\n";
		
		
		
		
	}
	
	
	

}
