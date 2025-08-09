package Groupchatapplication;

import java.io.*;
import java.net.*;
import java.util.*;

public class ChatServer {
    static Vector<ClientHandler> clients = new Vector<>();
    static int port = 6001;

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            System.out.println("✅ Chat Server is running on port " + port);

            while (true) {
                Socket socket = serverSocket.accept();
                System.out.println("🔗 New client connected: " + socket);

                DataInputStream dis = new DataInputStream(socket.getInputStream());
                DataOutputStream dos = new DataOutputStream(socket.getOutputStream());

                String username = dis.readUTF();
                ClientHandler client = new ClientHandler(socket, username, dis, dos);
                clients.add(client);

                Thread t = new Thread(client);
                t.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

class ClientHandler implements Runnable {
    Socket socket;
    String username;
    final DataInputStream dis;
    final DataOutputStream dos;

    public ClientHandler(Socket socket, String username, DataInputStream dis, DataOutputStream dos) {
        this.socket = socket;
        this.username = username;
        this.dis = dis;
        this.dos = dos;
    }

    @Override
    public void run() {
        String received;
        try {
            while (true) {
                received = dis.readUTF();
                System.out.println("📨 " + username + ": " + received);

                // Broadcast to all other clients
                for (ClientHandler client : ChatServer.clients) {
                    if (!client.username.equals(this.username)) {
                        client.dos.writeUTF(this.username + ": " + received);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("❌ Client disconnected: " + username);
        } finally {
            try {
                this.dis.close();
                this.dos.close();
                this.socket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
