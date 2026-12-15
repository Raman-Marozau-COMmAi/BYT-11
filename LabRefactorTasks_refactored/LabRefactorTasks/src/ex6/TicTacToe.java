package ex6;

import java.util.stream.IntStream;

public class TicTacToe {

	private static final char EMPTY = '-';

	private static final int CELL_COUNT = 9;

	private static final int NO_MOVE = -1;

	private static final int[][] WINNING_LINES = {
			{ 0, 1, 2 }, { 3, 4, 5 }, { 6, 7, 8 }, // rows
			{ 0, 3, 6 }, { 1, 4, 7 }, { 2, 5, 8 }, // columns
			{ 0, 4, 8 }, { 2, 4, 6 } // diagonals
	};

	private final String board;

	public TicTacToe(String board) {
		this.board = board;
	}

	public int suggestMove(char player) {
		return freeCells()
				.filter(cell -> isWinningMove(cell, player))
				.findFirst()
				.orElse(firstFreeCell());
	}

	public TicTacToe makeMove(int cell, char player) {
		if (!isFree(cell))
			throw new IllegalArgumentException("Cell " + cell + " is already taken");

		StringBuilder newBoard = new StringBuilder(board);
		newBoard.setCharAt(cell, player);
		return new TicTacToe(newBoard.toString());
	}

	public char winner() {
		for (int[] line : WINNING_LINES)
			if (isCompleted(line))
				return board.charAt(line[0]);
		return EMPTY;
	}

	private boolean isCompleted(int[] line) {
		char first = board.charAt(line[0]);
		return first != EMPTY
				&& board.charAt(line[1]) == first
				&& board.charAt(line[2]) == first;
	}

	private boolean isWinningMove(int cell, char player) {
		return makeMove(cell, player).winner() == player;
	}

	private int firstFreeCell() {
		return freeCells().findFirst().orElse(NO_MOVE);
	}

	private IntStream freeCells() {
		return IntStream.range(0, CELL_COUNT).filter(this::isFree);
	}

	private boolean isFree(int cell) {
		return board.charAt(cell) == EMPTY;
	}
}
