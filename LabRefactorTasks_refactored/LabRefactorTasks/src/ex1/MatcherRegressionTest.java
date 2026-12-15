package ex1;

import org.junit.Test;

import static org.junit.Assert.assertArrayEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

public class MatcherRegressionTest {

	private final Matcher matcher = new Matcher();

	@Test
	public void differenceEqualToDeltaMatches() {
		assertTrue(matcher.match(new int[] { 10 }, new int[] { 15 }, 100, 5));
		assertFalse(matcher.match(new int[] { 10 }, new int[] { 16 }, 100, 5));
	}

	@Test
	public void emptyArraysMatch() {
		assertTrue(matcher.match(new int[] {}, new int[] {}, 100, 5));
	}

	// Bug fix: match() used to write the clipped values back into the caller's array.
	@Test
	public void matchDoesNotModifyItsArguments() {
		int[] expected = { 10, 98 };
		int[] actual = { 12, 110 };

		assertTrue(matcher.match(expected, actual, 100, 5));

		assertArrayEquals(new int[] { 10, 98 }, expected);
		assertArrayEquals(new int[] { 12, 110 }, actual);
	}

	// Bug fix: the int subtraction used to overflow and report a match.
	@Test
	public void hugeDifferenceIsNotAMatch() {
		int[] expected = { Integer.MAX_VALUE };
		int[] actual = { Integer.MIN_VALUE };

		assertFalse(matcher.match(expected, actual, 100, 5));
	}
}
