# ChatApp 💬

A Java-based Client-Server Chat Application built using NetBeans IDE.
Two users can chat with each other in real-time using Socket Programming.

## How It Works
- **Server** listens on port `7777` for a client connection
- **Client** connects to the server using IP `127.0.0.1` (localhost)
- Both can **send and receive messages** at the same time using Threads
- Type `exit` to end the chat

## Technologies Used
- Java
- Socket Programming
- Multithreading
- NetBeans IDE

## How to Run

### Step 1 - Start the Server
1. Open the project in NetBeans
2. Run `Server.java`
3. You will see: `Server is waiting for client...`

### Step 2 - Start the Client
1. Run `Client.java`
2. You will see: `Connection done!!!`
3. Now both sides can start chatting!

## Project Structure
src/
chatapp/
Server.java   → Waits for client, reads & writes messages
Client.java   → Connects to server, reads & writes messages
nbproject/        → NetBeans project files
manifest.mf       → Manifest file

## Key Concepts Used
- `ServerSocket` — to listen for connections
- `Socket` — to establish connection
- `BufferedReader` — to read messages
- `PrintWriter` — to send messages
- `Threads` — so reading and writing happen simultaneously
