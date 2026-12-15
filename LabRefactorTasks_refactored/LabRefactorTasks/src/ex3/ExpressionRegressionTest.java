package ex3;

import org.junit.Test;

import static org.junit.Assert.assertThrows;

public class ExpressionRegressionTest {

	private final Expression six = new Expression(6);

	private final Expression zero = new Expression(0);

	@Test
	public void unknownOperatorIsReportedByEvaluate() {
		Expression e = new Expression('%', six, zero);

		assertThrows(IllegalStateException.class, e::evaluate);
	}

	@Test
	public void divisionByZeroIsReportedByEvaluate() {
		Expression e = new Expression('/', six, zero);

		assertThrows(ArithmeticException.class, e::evaluate);
	}

	// Bug fix: 'c' was the internal code for a constant, so this used to evaluate to 0.
	@Test
	public void letterCIsNotAnOperator() {
		Expression e = new Expression('c', six, six);

		assertThrows(IllegalStateException.class, e::evaluate);
	}
}
