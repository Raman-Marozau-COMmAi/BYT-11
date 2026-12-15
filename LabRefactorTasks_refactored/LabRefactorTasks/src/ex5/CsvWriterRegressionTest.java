package ex5;

import org.junit.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.Assert.assertEquals;

public class CsvWriterRegressionTest {

	// Same input as CsvWriterTest, which only prints the result and checks nothing.
	@Test
	public void writesTheOutputDocumentedInCsvWriterTest() {
		String[][] lines = {
				{},
				{ "only one field" },
				{ "two", "fields" },
				{ "", "contents", "several words included" },
				{ ",", "embedded , commas, included", "trailing comma," },
				{ "\"", "embedded \" quotes", "multiple \"\"\" quotes\"\"" },
				{ "mixed commas, and \"quotes\"", "simple field" } };

		assertWritten(lines,
				"",
				"only one field",
				"two,fields",
				",contents,several words included",
				"\",\",\"embedded , commas, included\",\"trailing comma,\"",
				"\"\"\"\",\"embedded \"\" quotes\",\"multiple \"\"\"\"\"\" quotes\"\"\"\"\"",
				"\"mixed commas, and \"\"quotes\"\"\",simple field");
	}

	// Bug fix: an unquoted line break used to split one record into two.
	@Test
	public void fieldsWithLineBreaksAreQuoted() {
		assertWritten(new String[][] { { "a\nb", "c" } }, "\"a\nb\",c");
		assertWritten(new String[][] { { "a\r\nb", "c" } }, "\"a\r\nb\",c");
	}

	@Test
	public void writesToStandardOutputByDefault() {
		PrintStream originalOut = System.out;
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();
		try {
			System.setOut(new PrintStream(buffer, true));
			new CsvWriter().write(new String[][] { { "two", "fields" } });
		} finally {
			System.setOut(originalOut);
		}

		assertEquals("two,fields" + System.lineSeparator(), buffer.toString());
	}

	private static void assertWritten(String[][] lines, String... expectedLines) {
		ByteArrayOutputStream buffer = new ByteArrayOutputStream();

		new CsvWriter().write(lines, new PrintStream(buffer, true));

		StringBuilder expected = new StringBuilder();
		for (String line : expectedLines)
			expected.append(line).append(System.lineSeparator());
		assertEquals(expected.toString(), buffer.toString());
	}
}
