package Day_44_Type_Of_Exception;

public class CustomException {

	public static void main(String args[]) {

		try {
			checkEligibility(0);
		} catch (InvalidAgeException e) {
			System.out.println(e.getMessage());
			System.out.println("Entered age : " + e.getAge());

		}

	}

	private static void checkEligibility(int age) throws InvalidAgeException {

		if (age <= 0) {
			throw new InvalidAgeException("Age cannot be Negative", age);
		}

		if (age > 18) {
			System.out.println("You are eligible for vote");
		}

	}

}

class InvalidAgeException extends Exception {

	int age;

	public InvalidAgeException(String msg, int age) {
		super(msg);
		this.age = age;
	}

	public int getAge() {
		return this.age;
	}

}
