package ex3;

public class Expression {

	private final Node node;

	public Expression(int constant) {
		this.node = new Constant(constant);
	}

	public Expression(char op, Expression left, Expression right) {
		this.node = new BinaryOperation(op, left, right);
	}

	public int evaluate() {
		return node.evaluate();
	}

	private interface Node {
		int evaluate();
	}

	private record Constant(int value) implements Node {
		@Override
		public int evaluate() {
			return value;
		}
	}

	private record BinaryOperation(char symbol, Expression left, Expression right) implements Node {
		@Override
		public int evaluate() {
			// Looked up here, not in the constructor: callers get the error
			// for an unknown operator from evaluate().
			return Operator.fromSymbol(symbol).apply(left.evaluate(), right.evaluate());
		}
	}
}
