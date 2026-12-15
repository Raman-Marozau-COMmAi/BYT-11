package ex2;

import org.junit.Test;

import java.util.Properties;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;
import static org.junit.Assert.assertTrue;

public class ConfigurationRegressionTest {

	@Test
	public void errorMessagesAreUnchanged() {
		assertLoadFails("monitor interval", null, "100", "200");
		assertLoadFails("monitor interval > 0", "0", "100", "200");
		assertLoadFails("duration", "10", null, "200");
		assertLoadFails("duration > 0", "10", "0", "200");
		assertLoadFails("duration % interval", "10", "99", "200");
		assertLoadFails("departure offset", "10", "100", null);
		assertLoadFails("departure > 0", "10", "100", "0");
		assertLoadFails("departure % interval", "10", "100", "199");
	}

	@Test
	public void gettersReturnLoadedValues() throws ConfigurationException {
		Configuration config = new Configuration();

		config.load(properties("10", "100", "200"));

		assertEquals(10, config.getInterval());
		assertEquals(100, config.getDuration());
		assertEquals(200, config.getDeparture());
	}

	// Bug fix: a non-numeric value used to escape as an unchecked NumberFormatException.
	@Test
	public void nonNumericValueIsAConfigurationError() {
		ConfigurationException e = assertLoadFails("interval is not an integer: ten", "ten", "100", "200");

		assertTrue(e.getCause() instanceof NumberFormatException);
	}

	// Bug fix: a failed load used to leave the object half updated.
	@Test
	public void failedLoadLeavesConfigurationUnchanged() throws ConfigurationException {
		Configuration config = new Configuration();
		config.load(properties("10", "100", "200"));

		assertThrows(ConfigurationException.class, () -> config.load(properties("7", "70", "200")));

		assertEquals(10, config.getInterval());
		assertEquals(100, config.getDuration());
		assertEquals(200, config.getDeparture());
	}

	private static ConfigurationException assertLoadFails(String message, String interval, String duration,
			String departure) {
		ConfigurationException e = assertThrows(ConfigurationException.class,
				() -> new Configuration().load(properties(interval, duration, departure)));
		assertEquals(message, e.getMessage());
		return e;
	}

	private static Properties properties(String interval, String duration, String departure) {
		Properties props = new Properties();
		setIfPresent(props, "interval", interval);
		setIfPresent(props, "duration", duration);
		setIfPresent(props, "departure", departure);
		return props;
	}

	private static void setIfPresent(Properties props, String key, String value) {
		if (value != null)
			props.setProperty(key, value);
	}
}
