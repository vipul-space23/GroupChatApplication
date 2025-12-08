# Real-Time Desktop Chat Application

Simple client-server desktop chat built in Java. Supports multiple clients, real-time two-way messaging, and a clean WhatsApp-style interface using Java Swing.

## Quick description

A lightweight desktop chat system with a central server that routes messages to connected clients. Designed to be easy to run and extend — good for learning sockets, threading and Swing GUI.

## Features

* Real-time messaging between multiple clients and the server
* Multi-client handling using Java sockets and threads
* Simple WhatsApp-style UI built with Java Swing
* Clean message flow and graceful client connect/disconnect handling

## Tech stack

* Java
* Java Swing (UI)
* Socket programming (TCP)

## Folder structure (suggested)

```
/src
  /server
    ChatServer.java
  /client
    ChatClient.java
    ChatWindow.java
/resources
  Homescreen.png
  loginpage.png
  chat-window.png
README.md
```

## How to run (compile and run with command line)

1. Open terminal and navigate to project root.
2. Compile all `.java` files:

```bash
javac -d out src/server/*.java src/client/*.java
```

3. Start the server (default port 5000):

```bash
java -cp out server.ChatServer 5000
```

4. Start each client in a new terminal:

```bash
java -cp out client.ChatClient localhost 5000
```

5. Enter a username in the client window and start chatting.

If you prefer an IDE, import the project into NetBeans or IntelliJ, set `server.ChatServer` and `client.ChatClient` run configurations and run similarly.


## Screenshots

(Place these image files in the repository root so GitHub will preview them)

```markdown
![Home Screen](Homescreen.png)
![Login Page](loginpage.png)
![Chat Window](chat-window.png)
![Multiple Clients](multiple-clients.png)
```

## Command line arguments

* `server.ChatServer [port]` — start server on given port (default 5000)
* `client.ChatClient [server-host] [port]` — connect to server (default `localhost 5000`)

## Notes on implementation ideas (what to check or extend)

* Server uses a thread per client and keeps a list of client output streams to broadcast messages.
* Consider adding message delivery ack, private messaging, or simple persistence later.
* For production style improvements, switch to nonblocking IO (NIO) and add authentication.

## Minimal example snippet (server accept loop)

```java
ServerSocket server = new ServerSocket(port);
while (true) {
    Socket clientSocket = server.accept();
    new Thread(new ClientHandler(clientSocket)).start();
}
```

## Contribution

Feel free to fork, raise issues, or open PRs. If you add features, update README screenshots and usage.

