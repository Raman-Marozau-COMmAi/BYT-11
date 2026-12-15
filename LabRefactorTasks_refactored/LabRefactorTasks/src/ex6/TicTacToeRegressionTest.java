package ex6;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

public class TicTacToeRegressionTest {

	@Test
	public void makeMoveReturnsANewGame() {
		TicTacToe before = new TicTacToe("XX-------");

		TicTacToe after = before.makeMove(2, 'X');

		assertEquals('X', after.winner());
		assertEquals('-', before.winner());
	}

	// Bug fix: the move used to replace the mark that was already in the cell.
	@Test
	public void makeMoveRejectsATakenCell() {
		TicTacToe game = new TicTacToe("X--------");

		assertThrows(IllegalArgumentException.class, () -> game.makeMove(0, 'O'));
	}
}
