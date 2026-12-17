package pl.checkers.app.rules;

import pl.checkers.app.Board;
import pl.checkers.app.Field;
import pl.checkers.app.Move;
import pl.checkers.app.Piece;

public class BasicMoveRules implements MoveRules {
    @Override public boolean legal(Board board, Piece.Color player, Move move) {
        Field a = move.from(), b = move.to();
        if (!a.onBoard() || !b.onBoard() || !a.dark() || !b.dark() || board.at(b) != null) return false;
        Piece piece = board.at(a);
        if (piece == null || piece.color() != player) return false;
        int dc = b.column() - a.column(), dr = b.row() - a.row();
        if (Math.abs(dc) != Math.abs(dr)) return false;
        if (Math.abs(dc) == 1) return dr == player.forward();
        if (Math.abs(dc) == 2) {
            Field middle = new Field(a.column() + dc / 2, a.row() + dr / 2);
            Piece jumped = board.at(middle);
            return jumped != null && jumped.color() != player;
        }
        return false;
    }
    @Override public Field captured(Board board, Move move) {
        if (Math.abs(move.to().column() - move.from().column()) != 2) return null;
        return new Field((move.from().column() + move.to().column()) / 2, (move.from().row() + move.to().row()) / 2);
    }
}   