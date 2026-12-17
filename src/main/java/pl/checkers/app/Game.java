package pl.checkers.app;

import pl.checkers.app.rules.BasicMoveRules;
import pl.checkers.app.rules.MoveRules;

public class Game {
    private final Board board;
    private final MoveRules rules;
    private Piece.Color turn = Piece.Color.WHITE;

    public Game() { this(Board.initial(), new BasicMoveRules()); }
    public Game(Board board, MoveRules rules) { this.board = board; this.rules = rules; }
    public synchronized String play(Piece.Color player, Move move) {
        if (player != turn) return "Błąd: teraz ruch mają " + turn + ".";
        if (!rules.legal(board, player, move)) return "Błąd: nielegalny ruch.";
        Field captured = rules.captured(board, move);
        board.move(move);
        if (captured != null) board.remove(captured);
        turn = turn.other();
        return "OK";
    }
    public synchronized Piece.Color turn() { return turn; }
    public synchronized String state() { return "Ruch: " + turn + "\n" + board; }
}