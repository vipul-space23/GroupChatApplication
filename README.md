# **💬 Real-Time Desktop Chat Application**

Simple client-server desktop chat built in Java. Supports multiple clients, real-time messaging, and a clean WhatsApp-style interface using Java Swing.

---

## **📝 Quick Description**

A lightweight desktop chat system with a central server that routes messages to all connected clients. Easy to run, simple to extend, and great for learning sockets, threading, and Swing GUI.

---

## **✨ Features**

* ⚡ Real-time messaging between multiple clients
* 👥 Multi-client handling using Java sockets and threads
* 💻 WhatsApp-style UI built with Java Swing
* 🔌 Smooth connect/disconnect handling
* 🧵 Multithreaded server for message broadcasting

---

## **🛠 Tech Stack**

* ☕ Java
* 🎨 Java Swing (UI)
* 🔗 Socket Programming (TCP)

---

## **📂 Suggested Folder Structure**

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

---

## **▶️ How to Run (Command Line)**

### **1. Compile the project**

```bash
javac -d out src/server/*.java src/client/*.java
```

### **2. Start the server (default port 5000)**

```bash
java -cp out server.ChatServer 5000
```

### **3. Start each client in a new terminal**

```bash
java -cp out client.ChatClient localhost 5000
```

### **4. Enter username & start chatting 🎉**

---

## **🖼 Screenshots**

*(Place these images in root of GitHub repo so they display correctly)*

```markdown
![Home Screen](Homescreen.png)
![Login Page](loginpage.png)
![Chat Window](chat-window.png)
![Multiple Clients](multiple-clients.png)
```

---

## **💡 Command Line Arguments**

| Command                           | Meaning                         |
| --------------------------------- | ------------------------------- |
| `server.ChatServer [port]`        | Start server on a specific port |
| `client.ChatClient [host] [port]` | Connect to server               |

---

## **🧠 Implementation Notes**

* Server uses **threads per client** and keeps a list of output streams for broadcasting.
* Can extend with:

  * 🔐 Login/authentication
  * 📁 Chat saving
  * 💬 Private messaging
  * 🌐 Non-blocking NIO for performance

---

## **📌 Minimal Server Snippet**

```java
ServerSocket server = new ServerSocket(port);
while (true) {
    Socket clientSocket = server.accept();
    new Thread(new ClientHandler(clientSocket)).start();
}
```

🤝 Contribution

Feel free to fork the repo, open issues, or submit improvements.
If you add features, update the README and screenshots.


