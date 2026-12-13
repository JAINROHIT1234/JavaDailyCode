package Day_41;

public class MultiCatch {

	public static void main(String[] args) {

		try {

			double marks = 98;
			double subject = 4;
			double average = marks / subject;

			System.out.println(average);

			String tempAddress = null;

			System.out.println(tempAddress.lastIndexOf(5));

			double balance[] = { 1, 2, 56, 84 };

			System.out.println(balance[2]);
			System.out.println(balance[7]);

		} catch (ArithmeticException e) {
			System.out.println("Minimum Subject should be 2 and Above");
		} catch (NullPointerException n) {
			System.out.println("Please Provide Valid tempAddress ");
		} catch (ArrayIndexOutOfBoundsException a) {
			System.out.println("This Index is Not Present");
		} catch (Exception e) {
			System.out.println("Fix Your Problem");
		}

	}

}
