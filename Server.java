//package Groupchatapplication;
//import java.io.BufferedReader;
//import java.io.BufferedWriter;
//import java.io.InputStreamReader;
//import java.io.OutputStreamWriter;
//import java.net.ServerSocket;
//import java.net.Socket;
//import java.util.Vector;
//import java.util.*;
//
//public class Server implements  Runnable{
//    Socket socket;
//    public static Vector client =new Vector();
//    public Server(Socket socket){
//        try{
//            this.socket =socket;
//        }catch(Exception e){
//            e.printStackTrace();
//        }
//    }
//    public void run(){
//        try{
//            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
//            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
//            client.add(writer);
//
//            while(true){
//                String data = reader.readLine().trim();
//                System.out.println("Received " + data);
//
//                for (int i = 0; i < client.size(); i++) {
//                    try{
//                        BufferedWriter bw = (BufferedWriter) client.get(i);
//                        bw.write(data);
//                        bw.write("\r\n");
//                        bw.flush();
//                    }catch(Exception e){
//                        e.printStackTrace();
//                    }
//                }
//            }
//        }catch(Exception e){
//            e.printStackTrace();
//        }
//    }
//
//    public static void main(String[] args)throws Exception {
//        ServerSocket s =new ServerSocket(2003);
//        while(true){
//            Socket socket  = s.accept();
//            Server server = new Server(socket);
//            Thread thread = new Thread(server);
//            thread.start();
//        }
//    }
//}

package Groupchatapplication;

import java.io.*;
import java.net.*;
import java.sql.*;
import java.util.*;

public class Server implements Runnable {
    Socket socket;
    public static Vector<BufferedWriter> clientList = new Vector<>();

    public Server(Socket socket) {
        this.socket = socket;
    }

    public void run() {
        try {
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            clientList.add(writer);

            while (true) {
                String data = reader.readLine().trim(); // e.g., "Vipul: Hello"
                System.out.println("Received: " + data);

                // ✅ Save to MySQL
                saveToDatabase(data);

                // ✅ Broadcast to all connected clients
                for (BufferedWriter bw : clientList) {
                    try {
                        bw.write(data);
                        bw.write("\r\n");
                        bw.flush();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Save message into MySQL
    public void saveToDatabase(String data) {
        try {
            // Split "Vipul: Hello" into username and message
            String[] parts = data.split(":", 2);
            String user = parts[0].trim();
            String message = parts.length > 1 ? parts[1].trim() : "";

            Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement("INSERT INTO messages (username, message) VALUES (?, ?)");
            ps.setString(1, user);
            ps.setString(2, message);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ✅ Main method to start server
    public static void main(String[] args) throws Exception {
        ServerSocket s = new ServerSocket(6001);
        System.out.println("✅ Server started on port 6001");

        while (true) {
            Socket socket = s.accept();
            Server server = new Server(socket);
            Thread thread = new Thread(server);
            thread.start();
        }
    }
}


