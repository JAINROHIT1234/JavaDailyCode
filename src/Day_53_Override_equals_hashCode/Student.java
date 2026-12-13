package Day_53_Override_equals_hashCode;

import java.util.Objects;

public class Student {

	int rollNo;
	String name;

	public Student(int rollNo, String name) {
		this.rollNo = rollNo;
		this.name = name;
	}

	public boolean equals(Object stu) {

		Student s = (Student) stu;

		return this.rollNo == s.rollNo;

	}

	public int hashCode() {

		return Objects.hash(rollNo);

	}

}
