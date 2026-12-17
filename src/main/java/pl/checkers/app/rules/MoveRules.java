package pl.checkers.app.rules;

import pl.checkers.app.Board;
import pl.checkers.app.Field;
import pl.checkers.app.Move;
import pl.checkers.app.Piece;

public interface MoveRules {
    boolean legal(Board board, Piece.Color player, Move move);
    Field captured(Board board, Move move);
}