package pl.checkers.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameTest {
    @Test void whiteStartsAndTurnsAlternateOnlyAfterLegalMove() {
        Game game = new Game();
        assertEquals(Piece.Color.WHITE, game.turn());
        assertEquals("Błąd: teraz ruch mają białe.", game.play(Piece.Color.BLACK, Move.parse("B6-A5")));
        assertEquals(Piece.Color.WHITE, game.turn());
        assertEquals("OK", game.play(Piece.Color.WHITE, Move.parse("A3-B4")));
        assertEquals(Piece.Color.BLACK, game.turn());
    }
    @Test void illegalMoveDoesNotChangeTheTurn() {
        Game game = new Game();
        assertEquals("Błąd: nielegalny ruch.", game.play(Piece.Color.WHITE, Move.parse("A3-B2")));
        assertEquals(Piece.Color.WHITE, game.turn());
    }
}