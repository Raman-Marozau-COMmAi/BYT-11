package ex2;

import java.util.Properties;

public class Configuration {

	// Package-private, not private, because ConfigurationTest reads them directly.
	// Code outside this package uses the getters.
	int interval;
	int duration;
	int departure;

	public void load(Properties props) throws ConfigurationException {
		int newInterval = readInt(props, "interval", "monitor interval");
		requirePositive(newInterval, "monitor interval");

		int newDuration = readInt(props, "duration", "duration");
		requirePositive(newDuration, "duration");
		requireMultipleOfInterval(newDuration, newInterval, "duration");

		int newDeparture = readInt(props, "departure", "departure offset");
		requirePositive(newDeparture, "departure");
		requireMultipleOfInterval(newDeparture, newInterval, "departure");

		// Assigned only after every check, so a failed load leaves the object unchanged.
		interval = newInterval;
		duration = newDuration;
		departure = newDeparture;
	}

	public int getInterval() {
		return interval;
	}

	public int getDuration() {
		return duration;
	}

	public int getDeparture() {
		return departure;
	}

	private static int readInt(Properties props, String key, String missingMessage)
			throws ConfigurationException {
		String text = props.getProperty(key);
		if (text == null)
			throw new ConfigurationException(missingMessage);
		try {
			return Integer.parseInt(text);
		} catch (NumberFormatException e) {
			throw new ConfigurationException(key + " is not an integer: " + text, e);
		}
	}

	private static void requirePositive(int value, String name) throws ConfigurationException {
		if (value <= 0)
			throw new ConfigurationException(name + " > 0");
	}

	private static void requireMultipleOfInterval(int value, int interval, String name)
			throws ConfigurationException {
		if (value % interval != 0)
			throw new ConfigurationException(name + " % interval");
	}
}
