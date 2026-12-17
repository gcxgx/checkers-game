package pl.checkers.app;

import java.io.*;
import java.net.*;
import java.util.*;

public class CheckersServer {
    private final Game game = new Game();
    private final List<Client> clients = new ArrayList<>();

    public static void main(String[] args) throws IOException {
        int port = args.length == 0 ? 5555 : Integer.parseInt(args[0]);
        new CheckersServer().run(port);
    }
    public void run(int port) throws IOException {
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("Serwer czeka na dwóch graczy na porcie " + port);
            while (clients.size() < 2) {
                Socket socket = server.accept();
                Piece.Color color = clients.isEmpty() ? Piece.Color.WHITE : Piece.Color.BLACK;
                Client client = new Client(socket, color);
                clients.add(client);
                client.out.println("ROLE " + color);
                new Thread(() -> handle(client)).start();
            }
            broadcast("STATE\n" + game.state());
        }
    }
    private void handle(Client client) {
        try (client.socket;
            BufferedReader in = new BufferedReader(new InputStreamReader(client.socket.getInputStream()))) {
            String line;
            while ((line = in.readLine()) != null) {
                try {
                    Move move = Move.parse(line);
                    String result = game.play(client.color, move);
                    client.out.println("RESULT " + result);
                    if (result.equals("OK")) broadcast("STATE\n" + game.state());
                } catch (IllegalArgumentException ex) {
                    client.out.println("RESULT Błąd: użyj formatu A3-B4.");
                }
            }
        } catch (IOException ignored) { }
    }

    private synchronized void broadcast(String message) {
        for (Client client : clients) client.out.println(message);
    }
    
    private record Client(Socket socket, Piece.Color color, PrintWriter out) {
        Client(Socket socket, Piece.Color color) throws IOException {
            this(socket, color, new PrintWriter(socket.getOutputStream(), true));
        }
    }
}