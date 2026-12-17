package pl.checkers.app;

import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class CheckersClient {
    public static void main(String[] args) throws IOException {
        String host = args.length > 0 ? args[0] : "localhost";
        int port = args.length > 1 ? Integer.parseInt(args[1]) : 5555;

        try (Socket socket = new Socket(host, port);
            BufferedReader server = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            Scanner console = new Scanner(System.in)) {
            Thread listener = new Thread(() -> {
                try { String line; 
                    while ((line = server.readLine()) != null) System.out.println(line);
                }
                catch (IOException ignored) {
                    System.out.println("Rozłączono z serwerem.");
                }
            });

            listener.setDaemon(true);
            listener.start();
            System.out.println("Wpisz ruch, np. A3-B4 (Ctrl+D kończy).");
            while (console.hasNextLine()) out.println(console.nextLine().trim());
        }
    }
}