# Java Socket Chat (Server/Client)

A tiny multi-client chat built with blocking sockets and threads.

## How it works
- `Server` listens on port **1234** and spawns a `ClientHandler` thread per connection.
- The client’s **first line** is the username.
- Messages are newline-terminated and flushed so `readLine()` returns.
- Type `/quit` in the client to disconnect.

## Files
- `Server.java` — accept loop, starts a new `ClientHandler` for each socket
- `ClientHandler.java` — reads lines from one client and broadcasts to all
- `Client.java` — console client; one thread listens, main thread sends

## Run
```bash
javac *.java
# Terminal 1
java Server
# Terminal 2 (and more)
java Client


## Credit
- All credit goes to https://www.youtube.com/watch?v=gLfuZrrfKes