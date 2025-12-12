import java.io.*;
import java.net.*;
import java.util.Scanner;

/**
 * Simple console client.
 * Usage: java Client <host> <port>
 *
 * Protocol: prints server lines, rea user input and sends lines to server.
 * You should send commands:
 *  - MSG <text>   (or type plain text, it willds be broadcast)
 *  - PM <user> <text>
 *  - LIST
 *  - QUIT
 */
public class Client {
    private final String host;
    private final int port;
    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public Client(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public void start() {
        try {
            socket = new Socket(host, port);
            in  = new BufferedReader(new InputStreamReader(socket.getInputStream(), "UTF-8"));
            out = new PrintWriter(new OutputStreamWriter(socket.getOutputStream(), "UTF-8"), true);

            // Thread to read server messages
            Thread reader = new Thread(() -> {
                try {
                    String line;
                    while ((line = in.readLine()) != null) {
                        System.out.println(line);
                    }
                } catch (IOException e) {
                    System.out.println("[SYSTEM] Disconnected from server.");
                }
            });
            reader.setDaemon(true);
            reader.start();

            // Main input loop
            Scanner scanner = new Scanner(System.in, "UTF-8");
            while (scanner.hasNextLine()) {
                String input = scanner.nextLine();
                if (input == null) break;
                out.println(input);
                if ("QUIT".equalsIgnoreCase(input.trim())) {
                    break;
                }
            }

            closeEverything();
        } catch (IOException e) {
            System.err.println("Client error: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void closeEverything() {
        try { if (socket != null) socket.close(); } catch (IOException ignored) {}
    }

    public static void main(String[] args) {
        String host = "localhost";
        int port = 9000;
        if (args.length > 0) host = args[0];
        if (args.length > 1) {
            try { port = Integer.parseInt(args[1]); } catch (NumberFormatException ignored) {}
        }
        new Client(host, port).start();
    }
}
