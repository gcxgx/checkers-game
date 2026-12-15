package pl.checkers.app;

public class Main {
    public static void main(String[] args) throws Exception {
        if (args.length > 0 && args[0].equalsIgnoreCase("server")) CheckersServer.main(new String[0]);
        else CheckersClient.main(args);
    }
}