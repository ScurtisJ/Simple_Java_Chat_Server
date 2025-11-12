import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private ServerSocket serverSocket = null; 

    public Server(ServerSocket serverSocket) throws Exception {
        this.serverSocket = serverSocket;
    }

    public void startServer(){
        System.out.println("Server has started on port " + serverSocket.getLocalPort());
        try {
            while(!serverSocket.isClosed()){ // Keep the server running 

                Socket socket = serverSocket.accept(); // Accept incoming connections
                System.out.println("A new client has connected!");
                ClientHandler clientHandler = new ClientHandler(socket); // Handle the client in a new thread

                Thread thread = new Thread(clientHandler);
                // when the .start() method is called, the run() method of the Runnable is executed in a new thread
                thread.start(); // Start the client handler thread
            }  
        } catch (Exception e) {
            e.printStackTrace(); 
            }
    }  

    public void closeServerSocket(){
        try {
            if(serverSocket != null){
                serverSocket.close(); // Close the server socket
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws Exception {
        ServerSocket serverSocket = new ServerSocket(1234); // Creates a server socket on port 1234, reserves the port for the server
        Server server = new Server(serverSocket); // Initialize the server object at the given port of 1234 and creates a socket on that port
        server.startServer(); // Start the server
    }
    

}

