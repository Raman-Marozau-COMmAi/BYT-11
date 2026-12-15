package ex4;

import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class PersonRegressionTest {

	@Test
	public void formatsNameWithoutMiddleName() {
		Person person = new Person("Smith", "Bob", null);

		assertEquals("Bob Smith", person.firstNameFirst());
		assertEquals("Smith, Bob", person.lastNameFirst());
	}

	@Test
	public void formatsNameWithMiddleName() {
		Person person = new Person("Jones", "Jenny", "J");

		assertEquals("Jenny J Jones", person.firstNameFirst());
		assertEquals("Jones, Jenny J", person.lastNameFirst());
	}
}
