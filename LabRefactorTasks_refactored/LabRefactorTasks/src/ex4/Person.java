package ex4;

public class Person {

	private final String last;

	private final String first;

	private final String middle;

	/**
	 * @param middle the middle name, or null if the person has none
	 */
	public Person(String last, String first, String middle) {
		this.last = last;
		this.first = first;
		this.middle = middle;
	}

	/** For example "Jenny J Jones". */
	public String firstNameFirst() {
		return givenNames() + " " + last;
	}

	/** For example "Jones, Jenny J". */
	public String lastNameFirst() {
		return last + ", " + givenNames();
	}

	private String givenNames() {
		return middle == null ? first : first + " " + middle;
	}
}
