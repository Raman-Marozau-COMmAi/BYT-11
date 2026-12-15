package ex3;

import java.util.function.IntBinaryOperator;

enum Operator {

	ADD('+', (left, right) -> left + right),
	SUBTRACT('-', (left, right) -> left - right),
	MULTIPLY('*', (left, right) -> left * right),
	DIVIDE('/', (left, right) -> left / right);

	private final char symbol;

	private final IntBinaryOperator calculation;

	Operator(char symbol, IntBinaryOperator calculation) {
		this.symbol = symbol;
		this.calculation = calculation;
	}

	static Operator fromSymbol(char symbol) {
		for (Operator operator : values())
			if (operator.symbol == symbol)
				return operator;
		throw new IllegalStateException("Unknown operator: " + symbol);
	}

	int apply(int left, int right) {
		return calculation.applyAsInt(left, right);
	}
}
