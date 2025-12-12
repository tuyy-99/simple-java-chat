# simple-java-chat

A lightweight multi-client chat application built with plain Java sockets. It runs entirely in the terminal and is great for learning about networking, threading, and simple communication protocols.

---

## 🚀 Overview

This project contains:

* **Server.java** – accepts client connections, manages usernames, broadcasts messages.
* **ClientHandler.java** – handles each connected user.
* **Client.java** – simple terminal-based chat client.

Clients can send broadcast messages, private messages, list online users, and disconnect safely.

---

## ✨ Features

* Multiple users connected at the same time
* Unique username validation
* Private messaging (`PM <user> <text>`)
* Broadcast messaging (`MSG <text>` or just plain text)
* List all online users (`LIST`)
* Clean exit (`QUIT`)
* UTF‑8 safe input/output

---

## 📁 Project Structure

```
simple-java-chat/
│
├── Server.java
├── ClientHandler.java
├── Client.java
└── README.md
```

---

## 🔧 Prerequisites

You only need:

* **Java 8+** installed
* A terminal (CMD/PowerShell/Bash)

Check Java:

```bash
java -version
```

---

## 🛠️ Compile the project

Inside the project folder, run:

```bash
javac *.java
```

This produces `.class` files for all three components.

---

## 🖥️ Run the Server

Default port is **9000**, but you can choose another.

```bash
java Server 9000
```

You should see:

```
Starting server on port 9000 ...
Server started. Waiting for clients...
```

---

## 💬 Run a Client (in another terminal)

```bash
java Client localhost 9000
```

You’ll be asked to enter a username.

Open multiple terminals to simulate multiple users.

---

## 📡 Chat Commands

| Command            | Description               |
| ------------------ | ------------------------- |
| `MSG <text>`       | Sends a broadcast message |
| `<text>`           | Same as MSG (implicit)    |
| `PM <user> <text>` | Sends a private message   |
| `LIST`             | Shows all connected users |
| `QUIT`             | Disconnects from server   |

---

## 🧪 Example Session

User A:

```
Enter username:
alex
MSG Hello everyone!
```

User B:

```
Enter username:
mira
PM alex hey alex!
LIST
```

---