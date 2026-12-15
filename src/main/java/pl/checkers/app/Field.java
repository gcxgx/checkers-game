package pl.checkers.app;

public record Field(int column, int row) {
    public boolean onBoard() { return column >= 0 && column < 8 && row >= 1 && row <= 8; }
    public boolean dark() { return onBoard() && (column + row) % 2 == 1; }
    public static Field parse(String text) {
        if (text == null || !text.matches("[A-Ha-h][1-8]")) throw new IllegalArgumentException("Pole musi mieć format A1-H8");
        return new Field(Character.toUpperCase(text.charAt(0)) - 'A', text.charAt(1) - '0');
    }
    @Override public String toString() { return "" + (char)('A' + column) + row; }
}