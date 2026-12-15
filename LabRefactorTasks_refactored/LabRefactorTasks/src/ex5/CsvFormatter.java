package ex5;

import java.util.Arrays;
import java.util.stream.Collectors;

class CsvFormatter {

	private static final String SEPARATOR = ",";

	private static final String QUOTE = "\"";

	String formatLine(String[] fields) {
		return Arrays.stream(fields)
				.map(CsvFormatter::formatField)
				.collect(Collectors.joining(SEPARATOR));
	}

	private static String formatField(String field) {
		return needsQuoting(field) ? quote(field) : field;
	}

	private static boolean needsQuoting(String field) {
		return field.contains(SEPARATOR) || field.contains(QUOTE)
				|| field.contains("\n") || field.contains("\r");
	}

	private static String quote(String field) {
		return QUOTE + field.replace(QUOTE, QUOTE + QUOTE) + QUOTE;
	}
}
