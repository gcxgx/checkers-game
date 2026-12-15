package pl.checkers.app;

public record Move(Field from, Field to) {
    public static Move parse(String text) {
        if (text == null || !text.matches("(?i)[A-H][1-8]-[A-H][1-8]")) throw new IllegalArgumentException("Użyj formatu A3-B4");
        return new Move(Field.parse(text.substring(0, 2)), Field.parse(text.substring(3, 5)));
    }
}