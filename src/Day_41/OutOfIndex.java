package Day_41;

public class OutOfIndex {

	public static void main(String[] args) {
		try {
			int marks[] = { 85, 96, 74, 98, 85 };
			System.out.println(marks[0]);
			System.out.println(marks[2]);
			System.out.println(marks[6]);
		} catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Please Excess Valid Elements");
		}
	}

}
