package ex5;

import java.io.PrintStream;

public class CsvWriter {

	private final CsvFormatter formatter = new CsvFormatter();

	public void write(String[][] lines) {
		write(lines, System.out);
	}

	public void write(String[][] lines, PrintStream out) {
		for (String[] line : lines)
			out.println(formatter.formatLine(line));
	}
}
