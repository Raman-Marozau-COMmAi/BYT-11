package ex1;

public class Matcher {

	public boolean match(int[] expected, int[] actual, int clipLimit, int delta) {
		if (actual.length != expected.length)
			return false;

		for (int i = 0; i < expected.length; i++)
			if (!isWithinDelta(expected[i], clip(actual[i], clipLimit), delta))
				return false;

		return true;
	}

	private static int clip(int value, int limit) {
		return Math.min(value, limit);
	}

	private static boolean isWithinDelta(int expected, int actual, int delta) {
		// long, because the difference of two ints may not fit in an int
		return Math.abs((long) expected - actual) <= delta;
	}
}
