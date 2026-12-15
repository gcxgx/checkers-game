package pl.checkers.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MoveRulesTest {
    @Test void allowsForwardStepAndRejectsBackwardOrLongMove() {
        Board board = Board.initial();
        BasicMoveRules rules = new BasicMoveRules();
        assertTrue(rules.legal(board, Piece.Color.WHITE, Move.parse("A3-B4")));
        assertFalse(rules.legal(board, Piece.Color.WHITE, Move.parse("A3-B2")));
        assertFalse(rules.legal(board, Piece.Color.WHITE, Move.parse("A3-C5")));
    }
    @Test void capturesOpponentForwardOrBackwardAndRemovesIt() {
        Board board = new Board();
        board.put(Field.parse("C3"), new Piece(Piece.Color.WHITE));
        board.put(Field.parse("D4"), new Piece(Piece.Color.BLACK));
        Game game = new Game(board, new BasicMoveRules());
        assertEquals("OK", game.play(Piece.Color.WHITE, Move.parse("C3-E5")));
        assertNull(board.at(Field.parse("D4")));
        assertNotNull(board.at(Field.parse("E5")));

        Board backwardBoard = new Board();
        backwardBoard.put(Field.parse("C5"), new Piece(Piece.Color.WHITE));
        backwardBoard.put(Field.parse("D4"), new Piece(Piece.Color.BLACK));
        Game backwardGame = new Game(backwardBoard, new BasicMoveRules());
        assertEquals("OK", backwardGame.play(Piece.Color.WHITE, Move.parse("C5-E3")));
        assertNull(backwardBoard.at(Field.parse("D4")));
    }
    @Test void captureIsNotMandatoryAndOwnPiecesCannotBeCaptured() {
        Board board = new Board();
        board.put(Field.parse("C3"), new Piece(Piece.Color.WHITE));
        board.put(Field.parse("D4"), new Piece(Piece.Color.BLACK));
        Game game = new Game(board, new BasicMoveRules());
        assertEquals("OK", game.play(Piece.Color.WHITE, Move.parse("C3-B4")));
        assertEquals(1, board.count(Piece.Color.BLACK));

        Board own = new Board();
        own.put(Field.parse("C3"), new Piece(Piece.Color.WHITE));
        own.put(Field.parse("D4"), new Piece(Piece.Color.WHITE));
        assertFalse(new BasicMoveRules().legal(own, Piece.Color.WHITE, Move.parse("C3-E5")));
    }
}