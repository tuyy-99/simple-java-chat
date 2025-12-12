import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.*;

/**
 * Multi-client chat server.
 * Listens for incoming sockets and spawns a ClientHandler per connection.
 */
public class Server {
    private final int port;
    // username -> ClientHandler
    private final ConcurrentMap<String, ClientHandler> clients = new ConcurrentHashMap<>();

    public Server(int port) {
        this.port = port;
    }

    public void start() {
        System.out.println("Starting server on port " + port + " ...");
        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started. Waiting for clients...");
            while (true) {
                Socket socket = serverSocket.accept();
                // create handler (it will perform the username handshake)
                new Thread(new ClientHandler(this, socket)).start();
            }
        } catch (IOException e) {
            System.err.println("Server exception: " + e.getMessage());
            e.printStackTrace();
        }
    }

    // Register - returns true if username accepted
    public boolean registerClient(String username, ClientHandler handler) {
        // only accept non-empty unique usernames
        if (username == null || username.trim().isEmpty()) return false;
        return (clients.putIfAbsent(username, handler) == null);
    }

    public void unregisterClient(String username) {
        if (username != null) {
            clients.remove(username);
            broadcastSystemMessage(username + " has left the chat.");
        }
    }

    // Broadcast to everyone
    public void broadcast(String fromUser, String message) {
        String msg = fromUser + ": " + message;
        for (ClientHandler ch : clients.values()) {
            ch.send(msg);
        }
    }

    // Broadcast a system message
    public void broadcastSystemMessage(String message) {
        String msg = "[SYSTEM] " + message;
        for (ClientHandler ch : clients.values()) {
            ch.send(msg);
        }
    }

    // Send a private message. return true if recipient found
    public boolean privateMessage(String fromUser, String toUser, String message) {
        ClientHandler recipient = clients.get(toUser);
        if (recipient != null) {
            recipient.send("[PM from " + fromUser + "] " + message);
            // also send a copy back to sender for confirmation if present
            ClientHandler sender = clients.get(fromUser);
            if (sender != null) sender.send("[PM to " + toUser + "] " + message);
            return true;
        } else {
            ClientHandler sender = clients.get(fromUser);
            if (sender != null) sender.send("[SYSTEM] User '" + toUser + "' not found.");
            return false;
        }
    }

    // Return a snapshot list of usernames
    public List<String> listUsers() {
        return new ArrayList<>(clients.keySet());
    }

    public static void main(String[] args) {
        int port = 9000;
        if (args.length > 0) {
            try { port = Integer.parseInt(args[0]); } catch (NumberFormatException ignored) {}
        }
        new Server(port).start();
    }
}
