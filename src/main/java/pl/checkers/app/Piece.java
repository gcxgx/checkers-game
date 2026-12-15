package pl.checkers.app;

public record Piece(Color color) {
    public enum Color { WHITE, BLACK;
        public Color other() { return this == WHITE ? BLACK : WHITE; }
        public int forward() { return this == WHITE ? 1 : -1; }
        @Override public String toString() { return this == WHITE ? "białe" : "czarne"; }
    }
}