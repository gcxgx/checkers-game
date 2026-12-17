package pl.checkers.app;

public class Board {
    private final Piece[][] pieces = new Piece[8][8];

    public static Board initial() {
        Board board = new Board();
        for (int row = 1; row <= 3; row++) for (int col = 0; col < 8; col++)
            if (new Field(col, row).dark()) board.put(new Field(col, row), new Piece(Piece.Color.WHITE));
        for (int row = 6; row <= 8; row++) for (int col = 0; col < 8; col++)
            if (new Field(col, row).dark()) board.put(new Field(col, row), new Piece(Piece.Color.BLACK));
        return board;
    }

    public Piece at(Field field) { return field.onBoard() ? pieces[field.row() - 1][field.column()] : null; }
    void put(Field field, Piece piece) { pieces[field.row() - 1][field.column()] = piece; }
    void move(Move move) { put(move.to(), at(move.from())); put(move.from(), null); }
    void remove(Field field) { put(field, null); }
    public int count(Piece.Color color) {
        int count = 0;
        for (Piece[] row : pieces) for (Piece piece : row) if (piece != null && piece.color() == color) count++;
        return count;
    }
    
    @Override public String toString() {
        StringBuilder out = new StringBuilder();
        for (int row = 8; row >= 1; row--) {
            out.append(row).append(" ");
            for (int col = 0; col < 8; col++) {
                Piece piece = at(new Field(col, row));
                out.append(piece == null ? (new Field(col, row).dark() ? "." : " ") : piece.color() == Piece.Color.WHITE ? "b" : "c").append(' ');
            }
            out.append('\n');
        }
        return out.append("  A B C D E F G H").toString();
    }
}