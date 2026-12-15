package pl.checkers.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    @Test void startingBoardHasTwelvePiecesPerSideOnDarkSquares() {
        Board board = Board.initial();
        assertEquals(12, board.count(Piece.Color.WHITE));
        assertEquals(12, board.count(Piece.Color.BLACK));
        assertNotNull(board.at(Field.parse("A1")));
        assertNull(board.at(Field.parse("B1")));
    }
}