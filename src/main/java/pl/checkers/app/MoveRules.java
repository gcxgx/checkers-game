package pl.checkers.app;

public interface MoveRules {
    boolean legal(Board board, Piece.Color player, Move move);
    Field captured(Board board, Move move);
}